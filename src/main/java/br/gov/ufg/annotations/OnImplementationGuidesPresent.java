package br.gov.ufg.annotations;

import br.gov.ufg.AppProperties;
import br.gov.ufg.util.EnvironmentHelper;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

public class OnImplementationGuidesPresent implements Condition {
	@Override
	public boolean matches(ConditionContext conditionContext, AnnotatedTypeMetadata metadata) {

		AppProperties config = EnvironmentHelper.getConfiguration(conditionContext, "hapi.fhir", AppProperties.class);
		if (config == null) return false;
		if (config.getImplementationGuides() == null) return false;
		return !config.getImplementationGuides().isEmpty();
	}
}
