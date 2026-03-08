(ns aws-flashcards.kinesis
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon Kinesis?"
    :a "Real-time streaming data platform with multiple services: Data Streams, Firehose, Analytics, Video Streams."}
   {:q "What is Kinesis Data Streams?"
    :a "Real-time data streaming service. Producers send data to streams, consumers process in real-time. Data retained 1-365 days."}
   {:q "What is a Kinesis Shard?"
    :a "Unit of capacity. Each shard: 1MB/sec or 1000 records/sec write, 2MB/sec read. Scale by adding/removing shards."}
   {:q "What is a Kinesis Producer?"
    :a "Application that puts data into stream. Uses Kinesis Producer Library (KPL), SDK, or Kinesis Agent."}
   {:q "What is a Kinesis Consumer?"
    :a "Application that processes data from stream. Uses Kinesis Client Library (KCL), Lambda, Kinesis Analytics, or SDK."}
   {:q "What is Kinesis Data Firehose?"
    :a "Loads streaming data to destinations: S3, Redshift, Elasticsearch, Splunk, HTTP endpoints. Near real-time (60 sec buffer)."}
   {:q "What is the difference between Kinesis Streams and Firehose?"
    :a "Streams: real-time, custom processing, retain data, manual scaling. Firehose: near real-time, auto-scaling, direct to storage."}
   {:q "What is Kinesis Partition Key?"
    :a "Determines which shard record goes to. Same key = same shard = ordered within that key. Use high cardinality."}
   {:q "What is Kinesis Data Analytics?"
    :a "Process and analyze streaming data using SQL or Apache Flink. Sources: Kinesis Streams, Firehose. Outputs: Streams, Firehose, Lambda."}
   {:q "What is Kinesis Enhanced Fan-Out?"
    :a "Dedicated throughput per consumer (2MB/sec). Uses HTTP/2 server push. Higher cost but no sharing with other consumers."}
   {:q "What is Kinesis Data Retention?"
    :a "Default 24 hours, can extend to 365 days. Data can be replayed within retention period."}
   {:q "What is the Kinesis Client Library (KCL)?"
    :a "Library that handles: load balancing across consumers, checkpointing, handling failures. One KCL worker per shard."}
   {:q "What is Kinesis Scaling?"
    :a "Shard splitting (increase capacity) or merging (reduce cost). Reshard based on throughput needs. Or use On-demand mode."}
   {:q "What is Kinesis On-Demand Mode?"
    :a "Auto-scales capacity based on traffic. No provisioning or managing shards. Pay per GB data in/out."}
   {:q "What is Kinesis Firehose Data Transformation?"
    :a "Use Lambda to transform records before delivery. Examples: decompress, convert formats, enrich data."}
   {:q "What is Kinesis Firehose Buffer?"
    :a "Batches data before delivery. Buffer by size (1-128 MB) or time (60-900 sec). Whichever is reached first triggers delivery."}
   {:q "What is Kinesis Sequence Number?"
    :a "Unique identifier for each record. Assigned by Kinesis when record added to stream. Used for ordering and checkpointing."}
   {:q "What is Kinesis Server-Side Encryption?"
    :a "Encrypts data at rest using KMS. Automatic encryption/decryption for producers/consumers."}
   {:q "What is Kinesis IteratorAge Metric?"
    :a "Difference between current time and when last record was written. High value indicates consumer falling behind."}
   {:q "What are Kinesis Use Cases?"
    :a "Real-time analytics, log/event processing, IoT data ingestion, clickstream analysis, gaming data feeds, video stream processing."}])

(defn flashcards []
  [flashcard-component "AWS Kinesis Flashcards" cards])
