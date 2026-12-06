# SAED — Exploratory Sales Analytics System

![Java](https://img.shields.io/badge/Java-132538?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Java_Swing-00858A?style=for-the-badge)
![OOP](https://img.shields.io/badge/Object_Oriented_Programming-132538?style=for-the-badge)
![Data Analysis](https://img.shields.io/badge/Data_Analysis-00858A?style=for-the-badge)
![CSV](https://img.shields.io/badge/CSV-132538?style=for-the-badge)
![MVC](https://img.shields.io/badge/MVC-00858A?style=for-the-badge)

## Project Overview

SAED (Sistema de Análise Exploratória de Vendas) is a desktop application developed for the Object-Oriented Programming course at IPLUSO — Instituto Politécnico da Lusofonia.

The application combines software development and exploratory data analysis, allowing users to import, validate, analyse and filter sales data through a graphical user interface built with Java Swing.

## Main Features

- CSV file import and processing
- Data validation and exception handling
- Online and physical sales management
- Descriptive statistical analysis
- Revenue aggregation by product category
- Sales filtering by minimum value, value range and category
- Text-based report generation and export
- Interactive graphical user interface

## Dataset

The included `vendas.csv` dataset contains:

- 18 sales records
- 7 variables
- 2 product categories
- Online and physical sales
- Sales recorded between 1 and 18 April 2026

| Variable | Description |
|---|---|
| tipo | Sales channel |
| produto | Product name |
| categoria | Product category |
| valor | Unit price |
| quantidade | Quantity sold |
| data | Sale date |
| origem | Physical store or online platform |

## Analytical Capabilities

| Metric | Description |
|---|---|
| Record count | Total number of sales records |
| Total quantity | Total number of products sold |
| Total revenue | Sum of unit prices multiplied by quantities |
| Average sale | Average transaction value |
| Maximum sale | Highest transaction value |
| Minimum sale | Lowest transaction value |
| Revenue by category | Aggregated sales value per product category |

## Software Architecture

The project follows an MVC-inspired architecture, separating data models, business logic, graphical interfaces and application control.

| Package | Responsibility |
|---|---|
| model | Sales entities, inheritance and custom exceptions |
| service | CSV processing, statistical analysis and report generation |
| controller | Communication between the interface and business logic |
| view | Java Swing graphical user interface |
| main | Application entry point |

## Application Screenshots

### Main Interface

![Main Interface](Projeto_POO/prints_relat%C3%B3rio/01_janela_inicial.png.png)

### CSV Data Import

![CSV Import](Projeto_POO/prints_relat%C3%B3rio/03_csv_carregado.png.png)

### Statistical Analysis

![Sales Analysis](Projeto_POO/prints_relat%C3%B3rio/04_analise_executada.png.png)

### Category Filtering

![Category Filtering](Projeto_POO/prints_relat%C3%B3rio/06_filtro_categoria.png.png)

### Exported Report

![Exported Report](Projeto_POO/prints_relat%C3%B3rio/08_relatorio_txt_aberto.png.png)

## Skills Demonstrated

### Software Development

- Object-Oriented Programming
- Abstraction and Encapsulation
- Inheritance and Polymorphism
- Interfaces and Abstract Classes
- Method Overloading and Overriding
- Exception Handling
- MVC-inspired Architecture
- Graphical User Interface Development

### Data Analysis

- CSV Data Processing
- Data Validation
- Descriptive Statistics
- Data Filtering
- Data Aggregation
- Sales and Revenue Analysis
- Automated Report Generation

## How to Run

1. Install JDK 25 and IntelliJ IDEA.
2. Open the `Projeto_POO` project folder.
3. Configure the project SDK if necessary.
4. Run `pt.ipluso.saed.main.Main`.
5. Import the included `vendas.csv` file.
6. Explore the analysis, filtering and report export features.

The application uses standard Java libraries and Java Swing.

## Documentation

The repository includes the original academic technical report, Java source code, sales dataset and eight application screenshots.

[View Technical Report (Portuguese)](Projeto_POO/Relatorio_Tecnico_POO_SAED_JoaoCaraNova.pdf)

## Language

The original source code, comments, graphical interface and technical report are written in European Portuguese (PT-PT).

The original academic files have been preserved. This README provides an English overview for international accessibility.

## Author

**João Cara Nova**

Data Science Student | IPLUSO | 2026

[LinkedIn](https://www.linkedin.com/in/joaocaranova) · [GitHub](https://github.com/joaocaranova)
