# Learning notes

## Retrieval-Augmented Generation

RAG is a pipeline: read documents, split them into overlapping chunks, embed chunks, retrieve the closest chunks for a question, and place those chunks in a generation prompt. Retrieval improves grounding but cannot guarantee truth; inspect sources and handle “not found” explicitly.

## Prompting

System messages set broad behavior, user messages provide the task, and assistant messages are prior turns or examples. Zero-shot gives only a task. Few-shot adds examples. A template keeps variable data separate from instructions. Ask for concise reasoning or an answer format rather than exposing private hidden reasoning.

## Production cautions

Treat model output as untrusted input. Validate JSON against a schema, restrict tool arguments, cap retries, redact secrets, monitor latency/cost, and show uncertainty when evidence is missing. Temperature changes sampling randomness; it does not make a model more factual.
