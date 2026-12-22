# LLM Coding: Basic to Intermediate with Java

This repository is a practical, beginner-friendly tour of Large Language Model (LLM) development using Java 17. The examples deliberately start offline: you can learn tokenization, vectors, retrieval, memory, prompts, tools, and error handling without an account or API key. A small API section shows how to check credentials and prepare a Java HTTP request.

## What is an LLM?

An LLM is a neural network trained on large text datasets to predict tokens. Modern models commonly use the Transformer architecture: token IDs become embeddings, attention mixes information across the context, feed-forward layers transform it, and output probabilities select the next token. This is a useful mental model, not a claim that the small demos are trained models.

## Concepts covered

LLM fundamentals and architecture, tokens and approximate token counts, context windows, system/user/assistant roles, zero-shot and few-shot prompting, safe reasoning instructions, templates, embeddings, cosine similarity, vector stores, semantic search, API credentials and HTTP integration, temperature and maximum output, document chunking, RAG, conversation memory, chat history, function calling, structured JSON, hallucination limits, retries, and basic application development.

## Layout

The numbered learning areas are represented by focused packages under `src/main/java/llm`: `fundamentals`, `tokens`, `prompts`, `embeddings`, `search`, `vector`, `parameters`, `api`, `rag`, `memory`, `documents`, `tools`, `structured`, `errors`, and `projects`. The original root Java learning files are preserved. The three mini projects are `SimpleChatbot`, `SemanticSearchProject`, and `BasicRagProject`.

## Prerequisites and running

Install JDK 17+ and Maven. From the repository root:

```text
mvn clean compile
mvn exec:java -Dexec.mainClass=llm.tokens.SimpleTokenizerDemo
mvn exec:java -Dexec.mainClass=llm.projects.BasicRagProject
```

Run any class by replacing the class name. The chatbot is interactive; type `exit` to stop. `TextDocumentReader` accepts an optional text-file path. Expected examples include `[Hello, ,, Java, !]`, an offline retrieved JVM answer, and a chatbot echo. Run all compiled examples without external calls with `mvn test` (there are no external-service tests).

## API configuration

API examples look for `OPENAI_API_KEY` and never print it. On PowerShell: `$env:OPENAI_API_KEY = "your-key"`. Without it, `ApiCredentialCheck` and `SimpleHttpApiExample` print a safe explanation and exit. The offline projects remain fully runnable. Never commit keys; `.gitignore` excludes common secret files and build/IDE output.

## Learning roadmap

1. Run fundamentals, tokens, prompts, and parameters.
2. Study embeddings, cosine similarity, vector storage, and semantic search.
3. Add documents, chunking, retrieval, memory, and RAG.
4. Explore API integration, tools, JSON validation, retries, and limitations.
5. Replace the offline project steps with a provider SDK only after understanding each boundary.

## References

Read the original Transformer paper, *Attention Is All You Need*; the tokenizer and model documentation for your chosen provider; Java's `HttpClient` documentation; and the OWASP guidance on LLM application risks. Provider APIs change, so consult the provider's current official documentation before production use.
