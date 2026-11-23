# File Processing API Test Automation

## Overview

This project contains automated tests for a Spring Boot file-processing API maintained in a separate repository.

The test suite validates the API's end-to-end behaviour, including:
- Reading ZIP files from a configured Input folder
- Validating supported and unsupported file types
- Handling missing and corrupt ZIP files
- Moving failed ZIPs to an Error folder
- Creating processed ZIP files
- Base64 encoding processed ZIPs
- Validating generated XML metadata
- Verifying API success and error responses

## Technology Stack
- Java
- Maven
- JUnit 5
- Cucumber / Gherkin
- REST Assured
- Bruno
- Java ZIP and XML APIs

## Testing Approach
The project primarily uses black-box integration testing.

**Cucumber** defines readable test scenarios using Given, When and Then.

**REST Assured** sends HTTP requests to the API and captures the responses.

**JUnit 5** provides assertions for API responses, filesystem changes, ZIP contents and generated outputs.

**Bruno** provides additional executable API collections for direct endpoint and response-contract testing.

## Test Coverage
The suite includes scenarios covering:
### Positive processing
* ZIP containing a single supported file
* ZIP containing multiple PDF/JPEG files
* Processed ZIP creation
* Base64 output creation
* Base64 decoding and byte-for-byte verification
* Generated XML metadata validation
### Error handling
* Missing input ZIP
* Corrupt ZIP
* Unsupported file types
* Mixed supported and unsupported files
* Multiple unsupported files
* Controlled HTTP error responses
* Failed ZIP movement to the Error folder
* Prevention of partial processing outputs

## Reporting
Cucumber produces test reports under:
````
target/
├── cucumber-report.html
├── cucumber.json
````
The report can also be used by CI tools such as Jenkins.

## Bruno
Bruno collections complement the Cucumber suite by providing direct API testing.
They validate areas such as:
* HTTP status codes
* response payloads
* successful processing
* validation failures
* missing files
* unsupported filenames

The Java/Cucumber tests provide the deeper filesystem, ZIP, Base64 and XML validation.

## Test Design
The framework is designed around:
* Readability: Gherkin scenarios describe expected behaviour clearly.
* Isolation: Test folders are reset between scenarios.
* Reusability: Common test behaviour is extracted into shared steps and utilities.
* Maintainability: Configuration, API interaction, test data and assertions are separated by responsibility.
* Repeatability: ZIP test data is generated programmatically where appropriate rather than relying on previous test execution.