package com.sample.detekt

import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.RuleSet
import io.gitlab.arturbosch.detekt.api.RuleSetId
import io.gitlab.arturbosch.detekt.api.RuleSetProvider

class SampleRuleSetProvider : RuleSetProvider {
    override val ruleSetId: RuleSetId = "sample-rules"

    override fun instance(config: Config): RuleSet = RuleSet(
        ruleSetId,
        listOf(
            BlankLineBeforeReturnRule(config),
        ),
    )
}
