# AWS Flashcards - Developer Associate Exam Prep

A comprehensive flashcard application built with ClojureScript and shadow-cljs to help you prepare for the AWS Certified Developer Associate exam.

## Features

- 🎯 **18 AWS Services Covered** - All key services for the Developer Associate exam
- 📱 **Interactive Flashcards** - Tap to reveal answers with smooth animations
- 📊 **Progress Tracking** - Track known vs learning cards in real-time
- 🎨 **Clean UI** - Dark theme optimized for extended study sessions
- ⚡ **Fast & Responsive** - Built with Reagent and shadow-cljs for optimal performance
- 🔄 **Client-side Routing** - Navigate between topics without page reloads

## Covered AWS Services

### Compute & Serverless
- **Lambda** - Extensive coverage on Lambda functions and patterns
- **EC2** - Elastic Compute Cloud instances and auto-scaling
- **ECS** - Container orchestration with Docker

### Storage
- **S3** - Object storage with versioning, lifecycle, and security
- **Storage** - EBS, EFS, FSx, and other storage services
- **DynamoDB** - NoSQL database with streams and DAX

### Networking & Content Delivery
- **VPC** - Virtual Private Cloud networking concepts
- **Route 53** - DNS and routing policies
- **CloudFront** - Content Delivery Network (CDN)

### Security & Identity
- **IAM** - Identity and Access Management
- **KMS** - Key Management Service for encryption
- **Cognito** - User authentication and authorization

### Developer Tools
- **Code Services** - CodeCommit, CodeBuild, CodeDeploy, CodePipeline
- **API Gateway** - API management and deployment
- **CloudWatch** - Monitoring, logs, and metrics

### Integration & Messaging
- **SQS/SNS** - Queue and notification services
- **Kinesis** - Real-time data streaming

### Database
- **RDS & Aurora** - Relational database services

## Getting Started

### Prerequisites

- Node.js (v14 or higher)
- Java JDK (for ClojureScript compilation)
- npm or yarn

### Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/aws-flashcards.git
cd aws-flashcards
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

4. Open your browser to `http://localhost:8080`

## Available Scripts

- `npm run dev` - Start development server with hot reload
- `npm run build` - Build production bundle
- `npm run server` - Start shadow-cljs server with nREPL

## Project Structure

```
aws-flashcards/
├── src/
│   └── aws_flashcards/
│       ├── core.cljs           # Main app entry point
│       ├── routes.cljs         # Client-side routing
│       ├── navigation.cljs     # Navigation UI component
│       ├── flashcard.cljs      # Reusable flashcard component
│       ├── iam.cljs           # IAM flashcards
│       ├── lambda.cljs        # Lambda flashcards
│       ├── s3.cljs            # S3 flashcards
│       ├── dynamodb.cljs      # DynamoDB flashcards
│       ├── ec2.cljs           # EC2 flashcards
│       ├── vpc.cljs           # VPC flashcards
│       ├── cloudwatch.cljs    # CloudWatch flashcards
│       ├── api_gateway.cljs   # API Gateway flashcards
│       ├── code_services.cljs # Code* services flashcards
│       ├── kinesis.cljs       # Kinesis flashcards
│       ├── kms.cljs           # KMS flashcards
│       ├── cognito.cljs       # Cognito flashcards
│       ├── sqs_sns.cljs       # SQS/SNS flashcards
│       ├── rds.cljs           # RDS & Aurora flashcards
│       ├── route53.cljs       # Route 53 flashcards
│       ├── cloudfront.cljs    # CloudFront flashcards
│       ├── ecs.cljs           # ECS flashcards
│       └── storage.cljs       # Storage services flashcards
├── public/
│   └── index.html             # HTML entry point
├── shadow-cljs.edn            # shadow-cljs configuration
├── deps.edn                   # Clojure dependencies
└── package.json               # npm dependencies
```

## Tech Stack

- **ClojureScript** - Functional programming for the web
- **Reagent** - Minimalistic React wrapper for ClojureScript
- **shadow-cljs** - ClojureScript build tool
- **Bidi** - Client-side routing library
- **Pushy** - HTML5 pushState wrapper

## Study Tips

1. **Start with fundamentals** - Begin with IAM, EC2, and VPC
2. **Focus on Lambda** - Lambda patterns are heavily tested
3. **Understand integration patterns** - How services work together
4. **Practice regularly** - Use the progress tracker to identify weak areas
5. **Review daily** - Consistent practice is key to retention

## Exam Coverage

This flashcard app covers the key domains of the AWS Certified Developer Associate exam:

- Deployment (22%)
- Security (26%)
- Development with AWS Services (30%)
- Refactoring (10%)
- Monitoring and Troubleshooting (12%)

## Contributing

Contributions are welcome! Feel free to:

- Add more flashcards
- Improve existing content
- Fix bugs or typos
- Enhance the UI/UX

## License

MIT License - feel free to use this for your exam preparation!

## Acknowledgments

Built for the AWS developer community preparing for certification. Good luck with your exam! 🎓

---

**Note:** This is a study aid and should be used in conjunction with official AWS documentation and hands-on practice.
