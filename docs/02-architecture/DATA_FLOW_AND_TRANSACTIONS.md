# Business Data Flow and Transaction Rules

## General request flow
JavaFX client -> HTTPS REST -> authentication and authorization -> tenant context -> application service -> domain validation -> repository -> MySQL -> response DTO.

## Sales posting
A future invoice-posting use case validates company, branch, customer, products, price, tax and available stock. It then records invoice state, stock movements and accounting journal lines in one local database transaction. If any required local write fails, the transaction rolls back.

## Procurement receipt
A future goods-receipt use case validates the purchase order and received quantities, records the receipt, creates stock movements and updates order fulfillment state. Supplier invoice matching and payable recognition follow configured accounting rules.

## Payment processing
Never hold a database transaction open while calling a payment provider. Create a pending payment attempt and idempotency record, call the provider outside the transaction, then verify the provider result through a signed webhook or authenticated status query. Finalize payment and accounting effects in a new transaction. Duplicate callbacks must be safe.

## Accounting
A journal entry is validated before posting. Total debits must equal total credits in the journal currency/base-currency rules. Posted journal lines are immutable. Corrections create reversal or adjustment entries.

## Concurrency
Use optimistic version checks for editable documents. Stock posting must lock or atomically update the relevant balance row and validate availability inside the same transaction. Define deadlock retry policy for safe, idempotent operations.

## External events
Use an outbox table when a committed business event must be delivered externally. Delivery is at-least-once; consumers must be idempotent. Do not assume exactly-once delivery across networks.
