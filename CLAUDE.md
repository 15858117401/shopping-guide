# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A Spring Boot 4.0.3 / Java 17 shopping-guide application built with LangChain4j for AI-powered features.

## Build & Run Commands

```bash
# Build (skip tests)
./mvnw clean package -DskipTests

# Run tests
./mvnw test

# Run application
./mvnw spring-boot:run
```

## Package Structure

All code lives under `com.example.demo` with these subpackages:

- `configuration/` — Spring `@Configuration` beans (AI model setup, etc.)
- `controller/` — Spring MVC `@RestController` or `@Controller` classes
- `model/` — Data model classes / records
- `service/` — Business logic; subpackages for `agent/`, `mcp/`, `rag/`, `tool/`

Entry point: `ShoppingGuideApplication.java`

## Dependencies

- `langchain4j` — core LLM abstractions (AiServices, ChatMemory, tools)
- `langchain4j-open-ai-official` — OpenAI chat/embedding model integration
- Add more LangChain4j modules from the BOM (version `${langchain4j.version}`) as needed
