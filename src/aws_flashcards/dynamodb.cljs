(ns aws-flashcards.dynamodb
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon DynamoDB?"
    :a "A fully managed NoSQL database service offering single-digit millisecond latency at any scale."}
   {:q "What is a DynamoDB Table?"
    :a "A collection of items (rows). Each item is a collection of attributes (columns). Schema-less except for primary key."}
   {:q "What is a DynamoDB Primary Key?"
    :a "Uniquely identifies each item. Two types: Partition Key only, or Partition Key + Sort Key (composite)."}
   {:q "What is a Partition Key?"
    :a "A hash key that determines the physical partition where data is stored. Must be unique for partition-only keys."}
   {:q "What is a Sort Key?"
    :a "A range key used with partition key to create composite primary keys. Enables sorting and range queries."}
   {:q "What are DynamoDB Indexes?"
    :a "Allow queries on non-primary-key attributes. Types: Local Secondary Index (LSI) and Global Secondary Index (GSI)."}
   {:q "What is a Global Secondary Index (GSI)?"
    :a "An index with different partition and sort keys from the base table. Can be created/deleted anytime. Has own throughput."}
   {:q "What is a Local Secondary Index (LSI)?"
    :a "An index with same partition key as base table but different sort key. Must be created at table creation time."}
   {:q "What are DynamoDB Capacity Modes?"
    :a "On-Demand (pay-per-request, automatic scaling) or Provisioned (set RCU/WCU, predictable cost)."}
   {:q "What is a Read Capacity Unit (RCU)?"
    :a "One strongly consistent read per second, or two eventually consistent reads per second, for items up to 4KB."}
   {:q "What is a Write Capacity Unit (WCU)?"
    :a "One write per second for items up to 1KB."}
   {:q "What is DynamoDB Streams?"
    :a "Captures time-ordered item-level changes (insert/update/delete) for up to 24 hours. Triggers Lambda or processes changes."}
   {:q "What is DynamoDB TTL?"
    :a "Time To Live — automatically deletes items after a specified timestamp. No write throughput cost."}
   {:q "What is DynamoDB Scan?"
    :a "Reads every item in a table. Expensive and slow. Use Query instead when possible."}
   {:q "What is DynamoDB Query?"
    :a "Efficiently retrieves items based on primary key values. Can filter on sort key and use filter expressions."}
   {:q "What is DynamoDB Conditional Write?"
    :a "Write succeeds only if specified conditions are met. Useful for optimistic locking and preventing overwrites."}
   {:q "What is DynamoDB Transaction?"
    :a "ACID operations across multiple items/tables. Uses TransactWriteItems and TransactGetItems APIs."}
   {:q "What is DynamoDB DAX?"
    :a "DynamoDB Accelerator — an in-memory cache providing microsecond latency for read-heavy workloads."}
   {:q "What is DynamoDB Global Tables?"
    :a "Multi-region, multi-active replication for globally distributed applications. Provides local read/write access."}
   {:q "What is DynamoDB Backup?"
    :a "On-demand backups (manual) or Point-In-Time Recovery (continuous backups with 35-day retention)."}])

(defn flashcards []
  [flashcard-component "AWS DynamoDB Flashcards" cards])
