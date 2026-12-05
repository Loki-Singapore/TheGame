package com.textgame.data.skill

import android.content.Context
import android.util.Log

/**
 * 运行时 Agent Skill 调用器。
 *
 * Skill 原文随 APK 打包在 assets/skills/<name>/ 下（SKILL.md + references/），
 * 不做裁剪或蒸馏。调用方指定 skill 名和本次任务命中的参考文件，[invoke]
 * 返回完整原文，由模型按 Skill 自己的规则执行。
 *
 * 文件在 APK 内不可变，读取结果按路径缓存在进程内。
 */
class SkillRepository(private val context: Context) {

    private val cache = mutableMapOf<String, String>()

    /**
     * 调用一个 Skill。
     *
     * @param skillName assets/skills 下的目录名，例如 "human-writing"
     * @param references 相对 skill 目录的参考文件，按 SKILL.md 的“按任务读取”选择，
     *                   例如 listOf("references/fiction.md")
     * @return SKILL.md 与参考文件的完整内容；缺失时返回空串并记录日志，不打断游戏
     */
    fun invoke(skillName: String, references: List<String> = emptyList()): String =
        buildString {
            append(read(skillName, "SKILL.md"))
            references.forEach { reference ->
                appendLine()
                appendLine()
                append(read(skillName, reference))
            }
        }

    private fun read(skillName: String, relativePath: String): String {
        val path = "skills/$skillName/$relativePath"
        return cache.getOrPut(path) {
            runCatching {
                context.assets.open(path).bufferedReader().use { it.readText() }
            }.getOrElse { error ->
                Log.w("SkillRepository", "无法读取 Skill 资源: $path", error)
                ""
            }
        }
    }
}
