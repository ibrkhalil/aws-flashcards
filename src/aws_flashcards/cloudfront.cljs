(ns aws-flashcards.cloudfront
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon CloudFront?"
    :a "Global Content Delivery Network (CDN). Caches content at edge locations for low latency. Integrates with S3, ALB, EC2, custom origins."}
   {:q "What is a CloudFront Distribution?"
    :a "Configuration for content delivery. Specifies origins, behaviors, caching rules. Two types: Web (HTTP/HTTPS) and RTMP (media streaming - deprecated)."}
   {:q "What is a CloudFront Edge Location?"
    :a "Data center that caches content close to users. 400+ edge locations globally. Reduces latency, improves performance."}
   {:q "What is a CloudFront Origin?"
    :a "Source of original content. Can be S3 bucket, HTTP server (ALB, EC2, on-premises), MediaPackage, MediaStore."}
   {:q "What is CloudFront Origin Access Identity (OAI)?"
    :a "Special CloudFront user to access S3 bucket privately. Bucket policy grants OAI access. Users can't bypass CloudFront."}
   {:q "What is CloudFront Origin Access Control (OAC)?"
    :a "Replacement for OAI. Better security, supports all S3 features (SSE-KMS, dynamic requests). Recommended over OAI."}
   {:q "What is CloudFront Cache Behavior?"
    :a "Pattern matching rules for different URL paths. Define different origins, TTLs, protocols per path pattern."}
   {:q "What is CloudFront TTL?"
    :a "How long objects cached at edge. Min TTL, Max TTL, Default TTL. Can use Cache-Control headers from origin."}
   {:q "What is CloudFront Invalidation?"
    :a "Remove objects from edge cache before expiration. Charged per path. Use versioning for free cache busting."}
   {:q "What are CloudFront Price Classes?"
    :a "Control edge locations used. All (best), 200 (exclude expensive), 100 (only cheapest). Lower price, higher latency for some users."}
   {:q "What is CloudFront Geo Restriction?"
    :a "Whitelist or blacklist countries. Prevent users from specific countries accessing content. Compliance/licensing."}
   {:q "What is CloudFront Signed URL?"
    :a "Time-limited URL for accessing restricted content. Include expiration, IP ranges, trusted signers. Individual file access."}
   {:q "What is CloudFront Signed Cookie?"
    :a "Like signed URL but for multiple files. User gets cookie, can access multiple restricted files. No URL changes."}
   {:q "What is CloudFront Field-Level Encryption?"
    :a "Additional encryption at edge for sensitive fields (credit cards, SSN). Extra layer beyond HTTPS. Decrypt at application."}
   {:q "What is CloudFront SSL/TLS?"
    :a "HTTPS between viewers and CloudFront. Options: CloudFront certificate (free), ACM certificate, custom certificate (SNI or dedicated IP)."}
   {:q "What is CloudFront Origin Shield?"
    :a "Additional caching layer between edge locations and origin. Reduces origin load, improves cache hit ratio. Extra cost."}
   {:q "What is CloudFront Lambda@Edge?"
    :a "Run Lambda at edge locations. Modify requests/responses. Use cases: A/B testing, auth, header manipulation, URL rewrites."}
   {:q "What are Lambda@Edge Trigger Points?"
    :a "Viewer Request, Viewer Response, Origin Request, Origin Response. Different capabilities and limits at each."}
   {:q "What is CloudFront Real-Time Logs?"
    :a "Get logs within seconds to Kinesis Data Streams. Monitor, analyze, troubleshoot in real-time. Choose sampling rate."}
   {:q "What is CloudFront vs S3 Transfer Acceleration?"
    :a "CloudFront: caching, global distribution, read-heavy. S3 TA: fast uploads to S3, write-heavy. Both use edge locations."}])

(defn flashcards []
  [flashcard-component "AWS CloudFront Flashcards" cards])
