package com.juan.consumer;

import com.juan.provider.api.SaludoService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Activator implements BundleActivator {

    @Override
    public void start(BundleContext context) throws Exception {
        System.out.println("== Iniciando Service Consumer Bundle ==");
        ServiceReference reference = context.getServiceReference(SaludoService.class.getName());
        if (reference != null) {
            SaludoService service = (SaludoService) context.getService(reference);
            System.out.println(service.saludar("Juan Carlos"));
        } else {
            System.out.println("El servicio SaludoService no está disponible aún.");
        }
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        System.out.println("== Deteniendo Service Consumer Bundle ==");
    }
}
