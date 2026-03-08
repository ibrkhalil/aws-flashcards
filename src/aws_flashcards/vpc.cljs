(ns aws-flashcards.vpc
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon VPC?"
    :a "Virtual Private Cloud — an isolated virtual network where you launch AWS resources with full control over IP ranges, subnets, and routing."}
   {:q "What is a Subnet?"
    :a "A range of IP addresses in your VPC. Public subnets have internet access via Internet Gateway; private subnets don't."}
   {:q "What is an Internet Gateway (IGW)?"
    :a "Horizontally scaled, redundant gateway that allows communication between VPC and the internet. One per VPC."}
   {:q "What is a NAT Gateway?"
    :a "Allows instances in private subnets to access the internet (outbound only) while remaining private. Managed by AWS."}
   {:q "What is a Route Table?"
    :a "Contains rules (routes) determining where network traffic is directed. Each subnet must be associated with one."}
   {:q "What is a VPC CIDR Block?"
    :a "IP address range for the VPC (e.g., 10.0.0.0/16). Defines available private IP addresses."}
   {:q "What is a Network ACL (NACL)?"
    :a "Stateless firewall at subnet level. Controls inbound/outbound traffic with numbered allow/deny rules. Return traffic must be explicitly allowed."}
   {:q "What is VPC Peering?"
    :a "Networking connection between two VPCs for private communication using private IPs. Not transitive."}
   {:q "What is AWS Transit Gateway?"
    :a "Hub that connects VPCs and on-premises networks. Simplifies network topology (star configuration instead of mesh)."}
   {:q "What is a VPC Endpoint?"
    :a "Privately connect VPC to AWS services without internet gateway. Types: Interface (ENI) and Gateway (S3, DynamoDB)."}
   {:q "What is AWS PrivateLink?"
    :a "Provides private connectivity between VPCs and services using Interface VPC Endpoints. Traffic stays on AWS network."}
   {:q "What is a VPN Connection?"
    :a "Encrypted connection between on-premises network and VPC using Virtual Private Gateway and Customer Gateway."}
   {:q "What is AWS Direct Connect?"
    :a "Dedicated physical network connection from on-premises to AWS. More consistent latency than internet-based connections."}
   {:q "What is an Elastic Network Interface (ENI)?"
    :a "Virtual network card with private IP, security groups, and MAC address. Can attach/detach from instances."}
   {:q "What is VPC Flow Logs?"
    :a "Captures IP traffic information for network interfaces. Useful for security analysis and troubleshooting."}
   {:q "What is the Default VPC?"
    :a "AWS creates one per region with public subnets, IGW, and route tables. Convenient but less secure than custom VPC."}
   {:q "What is a Bastion Host?"
    :a "EC2 instance in public subnet used to SSH/RDP into instances in private subnets. Also called Jump Box."}
   {:q "What is VPC DNS Resolution?"
    :a "enableDnsHostnames assigns public DNS names. enableDnsSupport enables Route 53 resolver for VPC."}
   {:q "What is an Egress-Only Internet Gateway?"
    :a "For IPv6 traffic only. Allows outbound internet access while blocking inbound connections."}
   {:q "What is the difference between NACL and Security Group?"
    :a "NACL: stateless, subnet-level, numbered rules, allow/deny. Security Group: stateful, instance-level, only allow rules."}])

(defn flashcards []
  [flashcard-component "AWS VPC Flashcards" cards])
