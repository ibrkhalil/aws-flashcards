(ns aws-flashcards.rds
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon RDS?"
    :a "Relational Database Service — managed database for MySQL, PostgreSQL, MariaDB, Oracle, SQL Server, Aurora. Handles provisioning, patching, backup."}
   {:q "What are RDS Backup Options?"
    :a "Automated backups (daily, 1-35 day retention, point-in-time recovery) and manual snapshots (user-initiated, kept until deleted)."}
   {:q "What is RDS Multi-AZ?"
    :a "Synchronous replication to standby in different AZ. Automatic failover for HA. Standby not used for reads."}
   {:q "What is RDS Read Replica?"
    :a "Asynchronous replication for read scaling. Can be in different region. Can promote to standalone. Up to 15 replicas (Aurora)."}
   {:q "What is Amazon Aurora?"
    :a "AWS-built MySQL/PostgreSQL-compatible database. 5x MySQL, 3x PostgreSQL performance. Cloud-native, auto-scaling storage."}
   {:q "What is Aurora Serverless?"
    :a "Auto-scales compute capacity based on demand. Pay per second. Ideal for variable/unpredictable workloads."}
   {:q "What is Aurora Global Database?"
    :a "Single database spanning multiple regions. <1 sec replication. Disaster recovery, low-latency global reads."}
   {:q "What is Aurora Parallel Query?"
    :a "Push down query processing to storage layer. Faster analytical queries on current data without affecting transactional workload."}
   {:q "What are RDS Storage Types?"
    :a "General Purpose SSD (gp2/gp3), Provisioned IOPS SSD (io1), Magnetic (legacy). Auto-scaling available."}
   {:q "What is RDS Parameter Group?"
    :a "Database engine configuration. Default or custom. Applied to DB instances. Changes may require reboot."}
   {:q "What is RDS Option Group?"
    :a "Additional features for specific engines (e.g., Oracle Advanced Security, SQL Server TDE)."}
   {:q "What is RDS Encryption?"
    :a "At rest: KMS encryption (enable at creation, includes backups/replicas). In transit: SSL/TLS. Can't encrypt existing unencrypted."}
   {:q "What is RDS IAM Database Authentication?"
    :a "Use IAM roles/users instead of password. Auth token valid 15 minutes. Supported: MySQL, PostgreSQL, Aurora."}
   {:q "What is RDS Maintenance Window?"
    :a "Weekly time for system maintenance, patches, minor version upgrades. Can be scheduled or immediate."}
   {:q "What is RDS Enhanced Monitoring?"
    :a "Real-time OS metrics. More granular than CloudWatch (down to 1 second). Shows processes consuming resources."}
   {:q "What is RDS Performance Insights?"
    :a "Database performance monitoring. Identify bottlenecks, analyze queries, visualize load. Free tier available."}
   {:q "What is Aurora Backtrack?"
    :a "Rewind database to specific point in time without restoring from backup. Up to 72 hours. MySQL-compatible only."}
   {:q "What is Aurora Clone?"
    :a "Fast copy of database using copy-on-write. Shares storage until data diverges. Ideal for testing."}
   {:q "What is RDS Proxy?"
    :a "Managed connection pool for RDS/Aurora. Reduces connection overhead, improves scalability. Fully serverless, auto-scaling."}
   {:q "What is Aurora Multi-Master?"
    :a "All nodes can write. Continuous availability, instant failover. Application connects to any node."}])

(defn flashcards []
  [flashcard-component "AWS RDS & Aurora Flashcards" cards])
