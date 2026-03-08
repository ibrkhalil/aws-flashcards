(ns aws-flashcards.s3
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon S3?"
    :a "Simple Storage Service — an object storage service offering scalability, data availability, security, and performance."}
   {:q "What is an S3 Bucket?"
    :a "A container for objects stored in S3. Bucket names must be globally unique across all AWS accounts."}
   {:q "What is an S3 Object?"
    :a "The fundamental entity stored in S3, consisting of data, a key (name), and metadata. Max size is 5TB."}
   {:q "What are S3 Storage Classes?"
    :a "Different tiers: Standard, Intelligent-Tiering, Standard-IA, One Zone-IA, Glacier Instant/Flexible/Deep Archive. Choose based on access patterns and cost."}
   {:q "What is S3 Versioning?"
    :a "Keeps multiple variants of an object in the same bucket. Protects against accidental deletes and allows rollback."}
   {:q "What is S3 Lifecycle Policy?"
    :a "Automates transitioning objects between storage classes or deleting them after a specified time period."}
   {:q "What is S3 Replication?"
    :a "Automatic, asynchronous copying of objects across buckets. Types: Cross-Region (CRR) and Same-Region (SRR)."}
   {:q "What is S3 Server-Side Encryption (SSE)?"
    :a "Encrypts data at rest. Options: SSE-S3 (AWS managed), SSE-KMS (KMS keys), SSE-C (customer provided keys)."}
   {:q "What is S3 Access Control?"
    :a "Managed via Bucket Policies (JSON), ACLs (legacy), IAM policies, and Block Public Access settings."}
   {:q "What is S3 Pre-Signed URL?"
    :a "A time-limited URL that grants temporary access to a private S3 object using your security credentials."}
   {:q "What is S3 CORS?"
    :a "Cross-Origin Resource Sharing — allows web applications from one domain to access S3 resources in another domain."}
   {:q "What is S3 Transfer Acceleration?"
    :a "Uses CloudFront edge locations to speed up uploads to S3 over long distances."}
   {:q "What is S3 Multipart Upload?"
    :a "Uploads large objects (>100MB recommended) in parts for improved throughput, parallel uploads, and quick recovery from failures."}
   {:q "What is S3 Event Notification?"
    :a "Triggers notifications (SNS, SQS, Lambda) when specified events occur (e.g., object created, deleted)."}
   {:q "What is S3 Static Website Hosting?"
    :a "Hosts static websites directly from an S3 bucket, with index and error documents."}
   {:q "What is S3 Consistency Model?"
    :a "Strong read-after-write consistency for all operations (PUTs and DELETEs) on objects."}
   {:q "What is S3 Object Lock?"
    :a "Prevents object deletion or modification for a fixed retention period or indefinitely (legal hold). Used for compliance."}
   {:q "What is S3 MFA Delete?"
    :a "Requires multi-factor authentication to permanently delete object versions or suspend versioning."}
   {:q "What is an S3 Access Point?"
    :a "Named network endpoints with dedicated access policies for managing data access at scale."}
   {:q "What is S3 Glacier for?"
    :a "Long-term archival storage with retrieval times from minutes to hours. Much cheaper than Standard storage."}])

(defn flashcards []
  [flashcard-component "AWS S3 Flashcards" cards])
