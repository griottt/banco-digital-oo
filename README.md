# Banco Digital OO (Java + Maven + Lombok)

Modelo OO do desafio (Conta Corrente / Poupança) com:
- Interfaces e classes abstratas
- Exceções de negócio
- BigDecimal para valores monetários
- Lombok para reduzir verbosidade
- Testes JUnit
- Execução via `exec-maven-plugin`

## Requisitos
- JDK 17+
- Maven 3.8+

## Rodar
```bash
mvn -q clean package
mvn -q exec:java
```

## Testes
```bash
mvn -q test
```
