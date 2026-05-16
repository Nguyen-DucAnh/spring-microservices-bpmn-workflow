# Spring PetClinic - Microservices Evolution with BPMN Workflow

[![Build Status](https://github.com/spring-petclinic/spring-petclinic-microservices/actions/workflows/maven-build.yml/badge.svg)](https://github.com/spring-petclinic/spring-petclinic-microservices/actions/workflows/maven-build.yml)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![BPMN](https://img.shields.io/badge/Workflow-BPMN%202.0-orange.svg)](https://www.omg.org/spec/BPMN/2.0/)

---

## ⚠️ Source Attribution & Disclaimer

> [!IMPORTANT]
> **This project is an evolution developed based on the official [Spring PetClinic Microservices](https://github.com/spring-petclinic/spring-petclinic-microservices).**  
> All core microservices architecture and original business logic are credited to the Spring Community. This repository serves as an advanced extension to demonstrate the integration of **BPMN-driven workflows** within a microservices ecosystem.

---

## 🌟 Project Evolution: Integrating BPMN Workflows

While the original Spring PetClinic provides a robust foundation for microservices, this project takes it a step further by introducing **Business Process Model and Notation (BPMN)** to orchestrate complex operations. 

By adding the `workflow-service`, we move away from hard-coded business logic to a dynamic, visual, and scalable process management system.

### Key Enhancements
- **Dynamic Workflow Engine**: Integrated a specialized workflow service to handle process state and transitions.
- **BPMN 2.0 Implementation**: Used BPMN to design and execute business processes like appointment scheduling, medical follow-ups, and billing cycles.
- **Service Orchestration**: The workflow service acts as a "brain," coordinating communication between the Customers, Vets, and Visits services.
- **Visual Process Monitoring**: Capability to track the lifecycle of a business process in real-time.

## 🏗️ Architecture

The system expands the classic PetClinic architecture with a dedicated orchestration layer:

1.  **Customers Service**: Handles owner and pet metadata.
2.  **Vets Service**: Manages veterinarian profiles and specialties.
3.  **Visits Service**: Records and tracks pet health visits.
4.  **Workflow Service (The Core Evolution)**: Executes BPMN processes and orchestrates cross-service tasks.
5.  **API Gateway**: Central entry point for all client requests.
6.  **Infrastructure**: Eureka Discovery, Config Server, and centralized logging.

## 🚀 Getting Started

### Prerequisites
- **Java 17+**
- **Docker Desktop**
- **Maven 3.8+**

### Quick Installation

1. **Clone the evolved repository**:
   ```bash
   git clone https://github.com/your-username/spring-petclinic-microservices-bpmn-workflow.git
   cd spring-petclinic-microservices-bpmn-workflow
