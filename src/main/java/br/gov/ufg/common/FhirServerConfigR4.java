package br.gov.ufg.common;

import ca.uhn.fhir.jpa.config.r4.JpaR4Config;
import br.gov.ufg.annotations.OnR4Condition;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Conditional(OnR4Condition.class)
@Import({JpaR4Config.class, StarterJpaConfig.class})
public class FhirServerConfigR4 {}
