package com.textgame.domain.model

import java.util.UUID

/**
 * 用户加载的技能。兼容 Agent Skills 的 SKILL.md 格式：
 * YAML frontmatter 提供 name / description，正文即技能指令。
 */
data class GameSkill(
    val id: String,
    val name: String,
    val description: String,
    val content: String,
    val enabled: Boolean = true
) {
    companion object {
        fun parse(raw: String, id: String = UUID.randomUUID().toString()): GameSkill? {
            val text = raw.replace("\r\n", "\n").trim().removePrefix("\uFEFF")
            if (text.isBlank()) return null

            val lines = text.split("\n")
            var name = ""
            var description = ""
            var bodyStart = 0

            if (lines.firstOrNull()?.trim() == "---") {
                var i = 1
                while (i < lines.size && lines[i].trim() != "---") {
                    val line = lines[i]
                    val colon = line.indexOf(':')
                    if (colon > 0 && !line.startsWith(" ") && !line.startsWith("\t")) {
                        val key = line.substring(0, colon).trim().lowercase()
                        val inline = line.substring(colon + 1).trim()
                        val value = if (inline == ">" || inline == "|" || inline == ">-" || inline == "|-") {
                            val sb = StringBuilder()
                            var j = i + 1
                            while (j < lines.size &&
                                (lines[j].isBlank() || lines[j].startsWith(" ") || lines[j].startsWith("\t"))
                            ) {
                                if (lines[j].isNotBlank()) sb.append(lines[j].trim()).append(' ')
                                j++
                            }
                            i = j - 1
                            sb.toString().trim()
                        } else {
                            inline.removeSurrounding("\"").removeSurrounding("'")
                        }
                        when (key) {
                            "name" -> name = value
                            "description" -> description = value
                        }
                    }
                    i++
                }
                bodyStart = if (i < lines.size) i + 1 else lines.size
            }

            val content = lines.drop(bodyStart).joinToString("\n").trim()
            if (name.isBlank()) {
                name = lines.drop(bodyStart)
                    .firstOrNull { it.isNotBlank() }
                    ?.trim()?.trimStart('#')?.trim()
                    .orEmpty()
            }
            if (name.isBlank()) name = "Skill ${id.take(4)}"
            if (description.isBlank()) {
                description = lines.drop(bodyStart)
                    .firstOrNull { it.isNotBlank() }
                    ?.trim()?.trimStart('#')?.trim()?.take(120)
                    .orEmpty()
            }

            return GameSkill(
                id = id,
                name = name,
                description = description,
                content = content.ifBlank { text }
            )
        }
    }
}
