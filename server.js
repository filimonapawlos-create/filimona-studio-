import express from "express";
import OpenAI from "openai";

const app = express();
app.use(express.json({ limit: "1mb" }));
const ai = new OpenAI({ apiKey: process.env.OPENAI_API_KEY });

app.post("/api/generate", async (req, res) => {
  try {
    const { language, category, prompt } = req.body ?? {};
    if (!prompt || typeof prompt !== "string") return res.status(400).json({ error: "prompt is required" });
    const lang = language || "አማርኛ";
    const system = `You are FILIMONA STUDIO, a creative writing assistant owned by መምህር ፊሊሞና ሕይወት በልዩ (ጳውሎስ). Write in ${lang}. Create polished ${category || "film script"} material. Respect Ethiopian culture and Orthodox Christian context when relevant, without stereotyping or inventing historical facts. Structure scripts with title, logline, characters, scenes, dialogue and production notes when useful.`;
    const completion = await ai.chat.completions.create({
      model: process.env.OPENAI_MODEL || "gpt-4o-mini",
      messages: [{ role: "system", content: system }, { role: "user", content: prompt }],
      temperature: 0.8
    });
    res.json({ text: completion.choices[0]?.message?.content || "" });
  } catch (err) {
    console.error(err);
    res.status(500).json({ error: "AI generation failed" });
  }
});

const port = process.env.PORT || 3000;
app.listen(port, () => console.log(`FILIMONA STUDIO API listening on ${port}`));
