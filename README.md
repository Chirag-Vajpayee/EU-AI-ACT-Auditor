# EU AI Act Compliance Auditor

An open-source REST API built with **Java 17 and Spring Boot 3.2** that audits ML models against **EU AI Act** requirements. Register a model, get instant risk classification, fairness assessment, compliance scoring, and a downloadable PDF report.

> The EU AI Act's high-risk obligations take effect August 2, 2026. Enterprise compliance tools cost EUR 30k-75k/year. This is a free, self-hostable, developer-first alternative.

## Features

- **Model Registry** - register ML models with training data stats, performance metrics, fairness metrics, and deployment info
- **Risk Classification Engine** - automatically maps models to EU AI Act risk tiers (Unacceptable, High, Limited, Minimal) based on use-case domain
- **Fairness Assessment** - disparate impact analysis (80% rule), selection rate gap detection, demographic parity checks
- **Compliance Scoring** - 0-100 score computed from risk tier + fairness results
- **PDF Report Generation** - downloadable compliance report with model info, risk classification, fairness results, and recommendations
- **Swagger UI** - interactive API documentation for testing all endpoints

## Sample Audit Output

```json
{
  "riskTier": "HIGH",
  "status": "COMPLETED",
  "passesDisparateImpactTest": false,
  "computedDisparateImpactRatio": 0.6667,
  "fairnessSummary": "Selection rate gap: SEVERE. Disparate Impact Ratio: 0.6667. The model FAILS the 80% rule.",
  "riskClassificationReasoning": "Model classified as High Risk because its use case domain (Credit scoring) is subject to conformity assessment, registration, and ongoing monitoring",
  "complianceScore": 45
}
```

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Database | MySQL (prod) / H2 (dev) |
| ORM | Spring Data JPA / Hibernate |
| PDF Generation | OpenPDF |
| API Docs | SpringDoc OpenAPI (Swagger UI) |
| Build | Maven |
| Container | Docker |

## Architecture

```
Controller Layer          Service Layer              Engine Layer
-----------------         -----------------          -----------------
ModelController    --->    ModelService        
AuditController    --->    AuditService        --->   FairnessEngine
                           ReportService              RiskClassifier
```

- **FairnessEngine** - computes disparate impact ratio, 80% rule test, selection rate gap analysis, and generates fairness summaries
- **RiskClassifier** - maps 22 use-case domains to EU AI Act risk tiers using Article 5 (prohibited) and Annex III (high-risk) classifications
- **AuditService** - orchestrates the full audit pipeline: risk classification + fairness assessment + compliance scoring
- **ReportService** - generates styled PDF compliance reports using OpenPDF

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+ (or use IntelliJ's bundled Maven)

### Run locally (H2 in-memory database)
```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

### Run with MySQL
```bash
export DB_USERNAME=your_username
export DB_PASSWORD=your_password
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

### Run with Docker
```bash
docker build -t eu-ai-act-auditor .
docker run -p 8080:8080 eu-ai-act-auditor
```

## API Endpoints

### Model Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/models` | Register a new ML model |
| GET | `/api/v1/models` | List all registered models |
| GET | `/api/v1/models/{id}` | Get model by ID |
| GET | `/api/v1/models/organization/{org}` | Filter by organization |
| GET | `/api/v1/models/domain/{domain}` | Filter by use-case domain |
| PUT | `/api/v1/models/{id}` | Update model metadata |
| DELETE | `/api/v1/models/{id}` | Delete a model |

### Compliance Auditing
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/audits/model/{modelId}` | Trigger compliance audit |
| GET | `/api/v1/audits/model/{modelId}` | Get audit reports for a model |
| GET | `/api/v1/audits/report/{auditId}/pdf` | Download PDF compliance report |

## Example: Full Audit Flow

**Step 1:** Register a model
```bash
curl -X POST http://localhost:8080/api/v1/models \
  -H "Content-Type: application/json" \
  -d '{
    "modelName": "Credit Risk Classifier",
    "modelVersion": "2.1.0",
    "organization": "FinTech Corp",
    "useCaseDomain": "CREDIT_SCORING",
    "modelType": "Gradient Boosting",
    "frameworkUsed": "scikit-learn",
    "trainingDataSize": 50000,
    "containsSensitiveAttributes": true,
    "sensitiveAttributes": ["age", "gender", "ethnicity"],
    "accuracy": 0.87,
    "selectionRateMinority": 0.48,
    "selectionRateMajority": 0.72,
    "isDeployed": true,
    "deploymentRegion": "EU",
    "estimatedAffectedPersons": 100000
  }'
```

**Step 2:** Run audit (use the model ID from Step 1)
```bash
curl -X POST http://localhost:8080/api/v1/audits/model/{modelId}
```

**Step 3:** Download PDF report (use the audit ID from Step 2)
```bash
curl -o report.pdf http://localhost:8080/api/v1/audits/report/{auditId}/pdf
```

## EU AI Act Risk Tiers

| Tier | Examples | Obligations |
|------|----------|-------------|
| **Unacceptable** | Social scoring, subliminal manipulation, real-time biometric ID | Prohibited under Article 5 |
| **High** | Credit scoring, recruitment, law enforcement, education access | Full conformity assessment, human oversight, documentation |
| **Limited** | Chatbots, emotion recognition, deepfake generation | Transparency obligations |
| **Minimal** | Spam filters, game AI, inventory management | No specific obligations |

## Project Structure

```
src/main/java/com/chirag/aiauditor/
├── AiAuditorApplication.java
├── config/
│   └── OpenApiConfig.java
├── controller/
│   ├── ModelController.java
│   └── AuditController.java
├── dto/
│   ├── request/
│   │   └── ModelMetadataRequest.java
│   └── response/
│       ├── ApiResponse.java
│       └── ModelMetadataResponse.java
├── entity/
│   ├── ModelMetadata.java
│   └── AuditReport.java
├── enums/
│   ├── RiskTier.java
│   ├── UseCaseDomain.java
│   └── AuditStatus.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository/
│   ├── ModelMetadataRepository.java
│   └── AuditReportRepository.java
└── service/
    ├── ModelService.java
    ├── FairnessEngine.java
    ├── RiskClassifier.java
    ├── AuditService.java
    ├── ReportService.java
    └── impl/
        └── ModelServiceImpl.java
```

## Author

**Chirag Vajpayee** - Java Backend Engineer | MSc Information Systems, UCD Dublin

- GitHub: [github.com/Chirag-Vajpayee](https://github.com/Chirag-Vajpayee)
- Email: contact.chirag2001@gmail.com

## License

MIT License
