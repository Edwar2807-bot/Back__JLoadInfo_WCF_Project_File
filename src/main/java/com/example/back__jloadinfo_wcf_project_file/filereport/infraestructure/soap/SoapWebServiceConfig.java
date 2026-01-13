package com.example.back__jloadinfo_wcf_project_file.filereport.infraestructure.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class SoapWebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext context) {

        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);

        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    // 🔹 ESTE ES EL BEAN QUE CREA EL WSDL
    @Bean(name = "file-report")
    public DefaultWsdl11Definition wsdl(XsdSchema fileReportSchema) {

        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("FileReportPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://project.example.com/file-report/soap");
        wsdl.setSchema(fileReportSchema);

        return wsdl;
    }

    @Bean
    public XsdSchema fileReportSchema() {
        return new SimpleXsdSchema(
                new ClassPathResource("xsd/file-report.xsd")
        );
    }

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan(
                "com.example.back__jloadinfo_wcf_project_file.filereport.contract.soap"
        );
        return marshaller;
    }
}