(ns aws-flashcards.ec2
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon EC2?"
    :a "Elastic Compute Cloud — provides resizable virtual servers (instances) in the cloud."}
   {:q "What is an EC2 Instance Type?"
    :a "Defines CPU, memory, storage, and network capacity. Categories: General Purpose, Compute, Memory, Storage, Accelerated Computing."}
   {:q "What is an AMI?"
    :a "Amazon Machine Image — a template containing OS, applications, and configurations to launch EC2 instances."}
   {:q "What is EC2 User Data?"
    :a "A script that runs automatically when an instance first starts. Used for bootstrapping and configuration."}
   {:q "What is an EC2 Security Group?"
    :a "A virtual firewall controlling inbound and outbound traffic. Stateful (return traffic automatically allowed)."}
   {:q "What are EC2 Placement Groups?"
    :a "Cluster (low latency, same AZ), Spread (critical instances on different hardware), Partition (distributed apps)."}
   {:q "What is EC2 Instance Store?"
    :a "Temporary block-level storage physically attached to host. Lost if instance stops/terminates. High IOPS."}
   {:q "What is Amazon EBS?"
    :a "Elastic Block Store — persistent block storage for EC2. Exists independently of instance lifecycle."}
   {:q "What are EBS Volume Types?"
    :a "gp3/gp2 (general SSD), io2/io1 (provisioned IOPS SSD), st1 (throughput HDD), sc1 (cold HDD)."}
   {:q "What is an EBS Snapshot?"
    :a "Point-in-time backup of an EBS volume stored in S3. Incremental backups. Can create AMIs from snapshots."}
   {:q "What are EC2 Purchasing Options?"
    :a "On-Demand, Reserved (1-3 years), Savings Plans, Spot (up to 90% off), Dedicated Hosts/Instances."}
   {:q "What are EC2 Spot Instances?"
    :a "Unused EC2 capacity at steep discounts. Can be interrupted with 2-minute notice when capacity needed."}
   {:q "What is an Elastic IP?"
    :a "A static public IPv4 address that can be remapped to different instances. Charged when not associated."}
   {:q "What is EC2 Auto Scaling?"
    :a "Automatically adjusts number of instances based on demand, health checks, or schedules to maintain availability and optimize costs."}
   {:q "What is an Auto Scaling Group (ASG)?"
    :a "Collection of EC2 instances with min/max/desired capacity, launch template, and scaling policies."}
   {:q "What is an EC2 Launch Template?"
    :a "Defines instance configuration (AMI, instance type, security groups, etc.) for launching instances or ASG."}
   {:q "What is EC2 Metadata?"
    :a "Instance information accessible from within the instance at http://169.254.169.254/latest/meta-data/"}
   {:q "What is an Elastic Network Interface (ENI)?"
    :a "A virtual network card with private IP, public IP, MAC address, and security groups. Can be moved between instances."}
   {:q "What is EC2 Hibernate?"
    :a "Saves RAM contents to EBS volume and stops instance. On restart, RAM is restored for faster boot."}
   {:q "What is EC2 Status Checks?"
    :a "System Status (AWS infrastructure) and Instance Status (OS/software). Failed checks trigger alarms/recovery."}])

(defn flashcards []
  [flashcard-component "AWS EC2 Flashcards" cards])
