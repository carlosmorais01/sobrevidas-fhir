package br.gov.ufg.ig;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.jpa.api.dao.DaoRegistry;
import ca.uhn.fhir.jpa.api.dao.IFhirResourceDao;
import ca.uhn.fhir.rest.api.server.SystemRequestDetails;
import jakarta.annotation.PostConstruct;
import org.hl7.fhir.r4.model.MetadataResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component("igLoader")
public class IgLoader {

	private final FhirContext fhirContext;
	private final DaoRegistry daoRegistry;

	public IgLoader(FhirContext fhirContext, DaoRegistry daoRegistry) {
		this.fhirContext = fhirContext;
		this.daoRegistry = daoRegistry;
	}

	@PostConstruct
	public void loadIg() throws Exception {
		var parser = fhirContext.newJsonParser();
		var resolver = new PathMatchingResourcePatternResolver();
		Resource[] resources = resolver.getResources("classpath:fhir/ig/*.json");

		for (Resource r : resources) {
			try (InputStream is = r.getInputStream()) {
				var resource = (MetadataResource) parser.parseResource(is);
				String resourceType = resource.getResourceType().name();

				IFhirResourceDao dao = daoRegistry.getResourceDao(resourceType);
				if (dao != null) {
					dao.update(resource, new SystemRequestDetails());
				}
			}
		}
	}
}