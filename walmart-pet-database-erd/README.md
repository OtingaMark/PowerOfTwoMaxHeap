# Walmart Pet Department Database ERD

This ERD models a normalized relational catalog, sales transactions, and product
shipments. The editable diagrams.net source is
`walmart_pet_department_erd.drawio`; the matching vector diagram and a
single-page landscape PDF are included beside it.

## Entities

- **Product** stores shared product data and references exactly one
  **Manufacturer**. `ProductType` is constrained to `FOOD`, `TOY`, or `APPAREL`
  and acts as the subtype discriminator.
- **PetFood**, **PetToy**, and **PetApparel** store only category-specific
  attributes. Each uses `ProductID` as both its primary key and a foreign key
  to `Product`.
- **Animal** and **ProductAnimal** represent product-to-animal associations.
  `ProductAnimal` has the composite primary key `(ProductID, AnimalID)`.
- **Customer** and **CustomerTransaction** store customers and dated
  transactions. Customer email is unique.
- **TransactionItem** resolves the transaction-to-product many-to-many
  relationship and stores quantity. Its composite primary key is
  `(TransactionID, ProductID)`.
- **WalmartLocation** and **Shipment** store locations and shipment origin and
  destination references.
- **ShipmentItem** resolves the shipment-to-product many-to-many relationship
  and stores quantity. Its composite primary key is `(ShipmentID, ProductID)`.

## Normalization and constraints

Shared product name and manufacturer data are stored once in `Product`;
manufacturer details are stored once in `Manufacturer`. Category attributes
are isolated in one-to-one subtype tables. Customers, animals, and locations
are referenced by keys rather than duplicated in transaction or shipment rows.
The product/animal, transaction/product, and shipment/product many-to-many
relationships each use a junction entity.

All primary and foreign keys are marked on the diagram. `Customer.Email` is
unique, and both quantity attributes are constrained to positive integers.
`Shipment.OriginLocationID` and `Shipment.DestinationLocationID` are separate
foreign keys to `WalmartLocation.LocationID`.

## Assumptions

1. Product categories are mutually exclusive and complete: each `Product`
   belongs to exactly one subtype, selected by `ProductType`. The subtype
   relationships show `0..1` from a product to each individual subtype. Ordinary
   foreign keys can ensure a subtype row refers to a product, but cannot enforce
   exactly one row across three subtype tables; use a deferred constraint,
   trigger, or transaction validation for that cross-table rule.
2. Every product must be associated with at least one animal. The ERD marks
   `Product` participation in `ProductAnimal` as `1..*`. A foreign key alone
   cannot enforce that minimum child-row count; enforce it with deferred
   validation or a trigger.
3. Junction primary keys allow at most one aggregated line per product in a
   transaction or shipment; `Quantity` records the number of units on that line.
