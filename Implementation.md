# Running Gemma 4 on Android NPU with LiteRT and Qualcomm QNN

This guide explains how to run the Gemma 4 E2B model natively on an Android device's NPU using the LiteRT framework and the Qualcomm QNN delegate.

## Prerequisites

- An Android device with a Snapdragon NPU (e.g., S25 Ultra, Snapdragon 8 Elite).
- Download the Gemma 4 model in the `.litertlm` format.

## Setup

1. **Download the Model**
   You can download the LiteRT model from HuggingFace:
   ```bash
   curl -L -o gemma-4-E2B-it.litertlm "https://huggingface.co/litert-community/gemma-4-E2B-it-litert-lm/resolve/main/gemma-4-E2B-it.litertlm"
   ```

2. **Push the Model to Device**
   Use `adb push` to copy the model to your device's download folder:
   ```bash
   adb push gemma-4-E2B-it.litertlm /sdcard/Download/
   ```

3. **Required Libraries**
   You must have the Qualcomm QNN libraries available on the device, often provided in `/data/local/tmp/gemma/litertl`.

## Dependencies

Ensure your `build.gradle.kts` includes the Google AI Edge LiteRT library for LLM inference.
