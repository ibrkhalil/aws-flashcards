(ns aws-flashcards.storage
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon EBS?"
    :a "Elastic Block Store — network-attached block storage for EC2. Persistent, can detach/reattach. Single AZ. Like a hard drive."}
   {:q "What are EBS Volume Types?"
    :a "SSD: gp3, gp2 (general), io2, io1 (high IOPS). HDD: st1 (throughput), sc1 (cold). Root volumes must be SSD."}
   {:q "What is EBS gp3?"
    :a "Latest general purpose SSD. 3,000 IOPS baseline (up to 16,000). 125 MB/s (up to 1,000). Cost-effective. Decouple IOPS and size."}
   {:q "What is EBS io2?"
    :a "Provisioned IOPS SSD. Up to 64,000 IOPS, 1,000 MB/s. 99.999% durability. For databases, critical workloads."}
   {:q "What is an EBS Snapshot?"
    :a "Point-in-time backup stored in S3. Incremental. Can copy across regions. Restore to new volume."}
   {:q "What is EBS Multi-Attach?"
    :a "Attach single io1/io2 volume to multiple EC2 instances in same AZ. Up to 16 instances. Clustered applications."}
   {:q "What is EBS Encryption?"
    :a "AES-256 encryption at rest and in transit. Uses KMS. Minimal performance impact. Snapshots of encrypted volumes are encrypted."}
   {:q "What is Amazon EFS?"
    :a "Elastic File System — managed NFS for Linux. Shared across multiple EC2 instances. Petabyte-scale, auto-scaling."}
   {:q "What are EFS Storage Classes?"
    :a "Standard (frequent access), Infrequent Access (IA - cost optimized). Lifecycle management auto-moves files to IA."}
   {:q "What are EFS Performance Modes?"
    :a "General Purpose (low latency), Max I/O (higher latency, higher throughput, >7000 files/sec)."}
   {:q "What are EFS Throughput Modes?"
    :a "Bursting (scales with size), Provisioned (fixed throughput), Elastic (auto-scales, recommended)."}
   {:q "What is Amazon FSx for Windows?"
    :a "Fully managed Windows file system. SMB protocol, Active Directory integration. Windows apps, shares."}
   {:q "What is Amazon FSx for Lustre?"
    :a "High-performance file system for compute-intensive workloads. HPC, ML, video processing. Integrates with S3."}
   {:q "What is EBS vs EFS vs Instance Store?"
    :a "EBS: network block, single instance*, persistent. EFS: network file, multiple instances, persistent. Instance: physical, ephemeral, highest performance."}
   {:q "What is S3 Glacier?"
    :a "Low-cost archival storage. Three tiers: Instant (ms), Flexible (minutes-hours), Deep Archive (hours). Minimum storage 90-180 days."}
   {:q "What is S3 Intelligent-Tiering?"
    :a "Automatically moves objects between access tiers. Frequent, Infrequent, Archive, Deep Archive. No retrieval fees, small monitoring fee."}
   {:q "What is AWS Storage Gateway?"
    :a "Hybrid storage service. On-premises access to cloud storage. Types: File, Volume, Tape Gateway."}
   {:q "What is AWS DataSync?"
    :a "Automated data transfer between on-premises and AWS (S3, EFS, FSx). Fast (10x faster than open source), encrypted, bandwidth throttling."}
   {:q "What is AWS Backup?"
    :a "Centralized backup across AWS services. Policies, schedules, lifecycle, cross-region/account. Supports EC2, EBS, RDS, DynamoDB, EFS, etc."}
   {:q "What is EBS Fast Snapshot Restore?"
    :a "Immediately initialize volumes from snapshots. No warm-up. Extra cost. Enable per AZ."}])

(defn flashcards []
  [flashcard-component "AWS Storage Services Flashcards" cards])
