# Out of stock, although the warehouse has 1,200

## What you see in the Back Office

1. Start the **Back Office** and open http://localhost:8082.
2. In **Warehouse stock order**, reserve **5** units of **SKU-311**: HTTP **409**, "Out of stock: SKU-311".
3. Reserve 5 units of **SKU-310**: it works.

The warehouse system holds 1,200 units of SKU-311, and nothing appears in the log.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/warehouse-out-of-stock-debug.txt`;
`prompts/exercises/warehouse-out-of-stock-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, reserving 5 units of SKU-311 fails with Out of stock, but the warehouse system holds 1,200 units of it. SKU-310 works fine, and there's no error in the log. Can you debug this with the IntelliJ IDEA debugger and show me why SKU-311 is out of stock? Don't change any code or data.
```
