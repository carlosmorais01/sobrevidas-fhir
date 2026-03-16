package br.gov.ufg.common.validation;

import br.gov.ufg.AppProperties;
import br.gov.ufg.util.EnvironmentHelper;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

public class OnRemoteTerminologyPresent implements Condition {
	@Override
	public boolean matches(ConditionContext conditionContext, AnnotatedTypeMetadata metadata) {

		AppProperties config = EnvironmentHelper.getConfiguration(conditionContext, "hapi.fhir", AppProperties.class);

		if (config == null) return false;
		if (config.getRemoteTerminologyServicesMap() == null) return false;
		return !config.getRemoteTerminologyServicesMap().isEmpty();
	}
}
