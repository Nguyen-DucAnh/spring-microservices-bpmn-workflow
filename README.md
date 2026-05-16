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

---

## 🛠️ Prerequisites & System Requirements <a name="prerequisites"></a>

Before you begin, ensure your development environment meets the following conditions:

**Hardware Requirements:**
- **RAM**: Minimum 8GB (16GB recommended). The microservices ecosystem requires at least **4GB of RAM dedicated to Docker**.
- **Storage**: ~5GB of free disk space for Docker images and build artifacts.

**Software Requirements:**
1. **Java**: JDK 17 or higher.
2. **Build Tool**: Maven 3.8+.
3. **Containerization**: Docker Desktop (Windows/Mac) or Docker Engine (Linux).
4. **Docker Compose**: Version 2.0+.
5. **Git**: For version control.

---

## 🚀 Installation & Setup Process <a name="instructions"></a>

Follow these steps to get the system up and running on your local machine:

**Instructions:**

1. **Clone the repository:**
   ```shell
   git clone https://github.com/your-username/spring-petclinic-microservices-bpmn-workflow.git
   cd spring-petclinic-microservices-bpmn-workflow
   ```

2. **Configure Docker Resources (Crucial):**
   Ensure Docker has enough resources. In Docker Desktop:
   - Go to **Settings** > **Resources**.
   - Set **Memory** to at least **4GB**.
   - Set **CPUs** to at least **2**.

3. **Build the project:**
   Use the Maven Wrapper to compile and package all microservices:
   ```shell
   ./mvnw clean install -DskipTests
   ```

4. **Launch the ecosystem:**
   Use Docker Compose to start all containers (Database, Infrastructure, and Microservices):
   ```shell
   docker-compose up -d
   ```

5. **Verify Service Availability:**
   The services take a few minutes to initialize. Monitor the **Discovery Server (Eureka)** at [http://localhost:8761](http://localhost:8761). 
   The system is ready when `CUSTOMERS-SERVICE`, `VETS-SERVICE`, `VISITS-SERVICE`, and `WORKFLOW-SERVICE` appear as **UP**.

---

## 🏗️ Architecture & Endpoints <a name="usage"></a>

The application consists of several specialized microservices. Once running, you can access them at the following locations:

| Service | Purpose | URL |
| :--- | :--- | :--- |
| **API Gateway** | Main Entry point & Web UI | [http://localhost:8080](http://localhost:8080) |
| **Discovery Server** | Eureka Service Registry | [http://localhost:8761](http://localhost:8761) |
| **Config Server** | Centralized Configuration | [http://localhost:8888](http://localhost:8888) |
| **Admin Server** | Monitoring Dashboard | [http://localhost:9090](http://localhost:9090) |
| **Workflow Engine** | BPMN Orchestration Layer | Managed by Workflow Service |

### Default Credentials
For administrative access to the Monitoring Dashboard (Spring Boot Admin):
- **Username**: `admin`
- **Password**: `admin`

---

## 📄 Documentation & Credits

This project honors the architectural patterns of the Spring ecosystem. For base documentation, please visit the [Spring PetClinic documentation](https://spring-petclinic.github.io/).

### Special Thanks
- **Spring Project Team**: For the original PetClinic microservices framework.
- **BPMN Community**: For providing the standards to build scalable workflows.

---
*Developed as an advanced extension of the Spring PetClinic sample application.*
