package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.evoedu.backend.User.Role;
import com.evoedu.backend.User.User;
import com.evoedu.backend.User.UserRepository;
import com.evoedu.backend.entities.Cargo;
import com.evoedu.backend.entities.CategoriaDeMadurez;
import com.evoedu.backend.entities.Dimension;
import com.evoedu.backend.entities.DimensionPME;
import com.evoedu.backend.entities.EnfoqueEvaluacion;
import com.evoedu.backend.entities.Formulario;
import com.evoedu.backend.entities.NivelEducativo;
import com.evoedu.backend.entities.Pregunta;
import com.evoedu.backend.entities.Respuesta;
import com.evoedu.backend.entities.Subdimension;
import com.evoedu.backend.entities.SubdimensionPME;
import com.evoedu.backend.entities.TipoInstitucion;
import com.evoedu.backend.repositories.ICargoRepository;
import com.evoedu.backend.repositories.ICategoriaDeMadurezRepository;
import com.evoedu.backend.repositories.IDimensionPMERepository;
import com.evoedu.backend.repositories.IDimensionRepository;
import com.evoedu.backend.repositories.IEnfoqueEvaluacionRepository;
import com.evoedu.backend.repositories.IFormularioRepository;
import com.evoedu.backend.repositories.INivelEducativoRepository;
import com.evoedu.backend.repositories.IPreguntaRepository;
import com.evoedu.backend.repositories.IRespuestaRepository;
import com.evoedu.backend.repositories.ISubdimensionPMERepository;
import com.evoedu.backend.repositories.ISubdimensionRepository;
import com.evoedu.backend.repositories.ITipoInstitucionRepository;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
public class DataLoaderService implements CommandLineRunner {
    @Autowired
    ICargoRepository data_cargo;

    @Autowired
    ICategoriaDeMadurezRepository data_cat_madurez;

    @Autowired
    IDimensionPMERepository data_dimension_pme;

    @Autowired
    IDimensionRepository data_dimension;

    @Autowired
    IEnfoqueEvaluacionRepository data_enfoque_evaluacion;

    @Autowired
    INivelEducativoRepository data_nvl_educativo;
    
    @Autowired
    IFormularioRepository data_formulario;

    @Autowired
    IPreguntaRepository data_pregunta;

    @Autowired
    ISubdimensionRepository data_subdimension;

    @Autowired
    IRespuestaRepository data_respuesta;

    @Autowired
    ISubdimensionPMERepository data_subdimension_pme;

    @Autowired
    ITipoInstitucionRepository data_tipo_institucion;

    @Autowired
    UserRepository data_user;
    
    @Value("${spring.mail.admin}")
    private String mailAdmin ;

    @Value("${spring.username.admin}")
    private  String usernameAdmin ;

    @Value("${spring.password.admin}")
    private  String passwordAdmin ;

    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        //insertDefaultCargos() ;
        insertDefaultCategoriaDeMadurez() ;
        insertDefaultDimensionesPME() ;
        insertDefaultDimensiones() ;
        insertDefaultEnfoquesEvaluaciones() ; 
        insertDefaultNivelesEducativos() ;
        insertDefaultSubdimensiones(); //DEPENDE DE DIMENSION - ENFOQUE EVALUACION
        insertDefaultSubdimensionesPME() ; // REQUIERE DE DIMENSION PME - SUBDIMENSION
        inserFormularios();
        insertDefaultTiposInstituciones();
        insertAdmin();
        System.out.println("SUCCESS!!!!!");
    }

    public void insertAdmin(){
        if (!data_user.existsById(1l)){
            User user = User.builder()
                .username(usernameAdmin)
                .email(mailAdmin)
                .password(passwordEncoder.encode(passwordAdmin))
                .role(Role.ADMIN)
                .enabled(true)
                .build();

            data_user.save(user);
        }    
    }

    public void inserFormularios(){
        if (!data_formulario.existsById(1L)) {
            //SE CREA EL FORMULARIO
            Formulario formulario1 =  new Formulario(null,"Formulario Global", 3, true);
            // SE CREAN LAS PREGUNTAS
            Pregunta pregunta1 = new Pregunta(null,"¿Qué grado de implementación tienen los sistemas de información en la comunidad educativa?", true,formulario1,data_subdimension.findById(1l).get());
            Pregunta pregunta2 = new Pregunta(null,"¿Qué tan desarrollados están los procesos de gestión del conocimiento?", true,formulario1,data_subdimension.findById(2l).get());
            Pregunta pregunta3 = new Pregunta(null,"¿Cómo se integran los datos en las decisiones de planificación estratégica en la institución educativa?", true,formulario1,data_subdimension.findById(3l).get());
            Pregunta pregunta4 = new Pregunta(null,"¿Qué tan efectivos son los protocolos de seguridad y privacidad?", true,formulario1,data_subdimension.findById(4l).get());
            Pregunta pregunta5 = new Pregunta(null,"¿Qué grado de integración tienen las TIC en el PEI?", true,formulario1,data_subdimension.findById(5l).get());
            Pregunta pregunta6 = new Pregunta(null,"¿Qué tan integradas están las TIC en otros planes institucionales (convivencia escolar, formación ciudadana, etc.)?", true,formulario1,data_subdimension.findById(6l).get());
            Pregunta pregunta7 = new Pregunta(null,"¿Qué nivel de acciones incluye el PME para la integración de TIC?", true,formulario1,data_subdimension.findById(7l).get());
            Pregunta pregunta8 = new Pregunta(null,"¿Qué tan eficiente es la asignación de recursos financieros para TIC?", true,formulario1,data_subdimension.findById(8l).get());
            Pregunta pregunta9 = new Pregunta(null,"¿Qué nivel de transparencia tiene la rendición de recursos destinados a TIC?", true,formulario1,data_subdimension.findById(9l).get());
            Pregunta pregunta10 = new Pregunta(null,"¿Qué tan adaptados están los procesos educativos para incluir el uso de TIC?", true,formulario1,data_subdimension.findById(10l).get());
            Pregunta pregunta11 = new Pregunta(null,"¿Se evalúan y mejoran regularmente los procesos educativos que incluyen TIC?", true,formulario1,data_subdimension.findById(11l).get());
            Pregunta pregunta12 = new Pregunta(null,"¿Qué tan estandarizados están los procedimientos para la integración de TIC?", true,formulario1,data_subdimension.findById(12l).get());
            Pregunta pregunta13 = new Pregunta(null,"¿Qué nivel de integración de TIC existe en el currículum?", true,formulario1,data_subdimension.findById(13l).get());
            Pregunta pregunta14 = new Pregunta(null,"¿Se identifican y sistematizan buenas prácticas relacionadas con el uso de TIC?", true,formulario1,data_subdimension.findById(14l).get());
            Pregunta pregunta15 = new Pregunta(null,"¿Qué nivel de uso tienen metodologías educativas innovadoras como Aprendizaje Basado en Proyectos (ABP) o Flipped Classroom con integración de TIC?", true,formulario1,data_subdimension.findById(15l).get());
            Pregunta pregunta16 = new Pregunta(null,"¿Qué nivel de competencia digital tiene la comunidad educativa?", true,formulario1,data_subdimension.findById(16l).get());
            Pregunta pregunta17 = new Pregunta(null,"¿Qué tan dispuesta está la comunidad a adoptar innovaciones tecnológicas?", true,formulario1,data_subdimension.findById(17l).get());
            Pregunta pregunta18 = new Pregunta(null,"¿Qué tan favorable es el clima organizacional para el uso de TIC?", true,formulario1,data_subdimension.findById(18l).get());
            Pregunta pregunta19 = new Pregunta(null,"¿Qué nivel de participación y compromiso tienen los estudiantes con el uso de las TIC?", true,formulario1,data_subdimension.findById(19l).get());
            Pregunta pregunta20 = new Pregunta(null,"¿Qué nivel de satisfacción tienen los estudiantes con respecto al uso de las TIC?", true,formulario1,data_subdimension.findById(20l).get());
            Pregunta pregunta21 = new Pregunta(null,"¿En qué medida se fomenta el desarrollo de competencias digitales en los estudiantes?", true,formulario1,data_subdimension.findById(21l).get());
            Pregunta pregunta22 = new Pregunta(null,"¿Cómo se utilizan las TIC para monitorear y apoyar el progreso académico de los estudiantes?", true,formulario1,data_subdimension.findById(22l).get());
            Pregunta pregunta23 = new Pregunta(null,"¿Qué tan accesible y equitativo es el uso de TIC para todos los estudiantes?", true,formulario1,data_subdimension.findById(23l).get());
            Pregunta pregunta24 = new Pregunta(null,"¿Qué nivel de planificación existe para la integración de TIC?", true,formulario1,data_subdimension.findById(24l).get());
            Pregunta pregunta25 = new Pregunta(null,"¿Qué nivel de monitoreo se realiza para evaluar el uso de TIC?", true,formulario1,data_subdimension.findById(25l).get());
            Pregunta pregunta26 = new Pregunta(null,"¿Se evalúa el impacto del uso de TIC en el proceso educativo?", true,formulario1,data_subdimension.findById(26l).get());
            Pregunta pregunta27 = new Pregunta(null,"¿Qué nivel de equipamiento tecnológico existe en la institución?", true,formulario1,data_subdimension.findById(27l).get());
            Pregunta pregunta28 = new Pregunta(null,"¿Qué tan robusta es la conectividad en la institución?", true,formulario1,data_subdimension.findById(28l).get());
            Pregunta pregunta29 = new Pregunta(null,"¿Qué nivel de soporte y mantenimiento se realiza a los equipos TIC?", true,formulario1,data_subdimension.findById(29l).get());
            Pregunta pregunta30 = new Pregunta(null,"¿Qué tan efectivas son las TIC en la comunicación con apoderados?", true,formulario1,data_subdimension.findById(30l).get());
            Pregunta pregunta31 = new Pregunta(null,"¿Se fomenta la participación activa de los apoderados en actividades educativas mediante el uso de TIC?", true,formulario1,data_subdimension.findById(31l).get());
            Pregunta pregunta32 = new Pregunta(null,"¿Cómo se utilizan las TIC para monitorear y apoyar tanto el desempeño académico como el comportamiento conductual de los estudiantes?", true,formulario1,data_subdimension.findById(32l).get());
            Pregunta pregunta33 = new Pregunta(null,"¿Qué tan efectivas son las TIC en la comunicación general entre la institución educativa y los actores de la comunidad escolar?", true,formulario1,data_subdimension.findById(33l).get());
            Pregunta pregunta34 = new Pregunta(null,"¿Qué tan activa es la comunidad educativa en generar impacto externo a través del uso de TIC?", true,formulario1,data_subdimension.findById(34l).get());
            Pregunta pregunta35 = new Pregunta(null,"¿Cómo comparte la comunidad educativa sus avances y buenas prácticas con otras instituciones?", true,formulario1,data_subdimension.findById(35l).get());
            Pregunta pregunta36 = new Pregunta(null,"¿Qué nivel de participación tiene la comunidad educativa en proyectos sociales relacionados con TIC?", true,formulario1,data_subdimension.findById(36l).get());
            // SE CREAN SUS RESPUESTAS

            List<Respuesta> lRespuestas1 = new ArrayList<>();
            // Respuestas para uso de sistema  
            Respuesta respuesta1 = new Respuesta(null, "No se utilizan sistemas.", 1,pregunta1);
            Respuesta respuesta2 = new Respuesta(null, "Uso básico en procesos administrativos.", 2,pregunta1);
            Respuesta respuesta3 = new Respuesta(null, "Uso moderado en algunas áreas.", 3,pregunta1);
            Respuesta respuesta4 = new Respuesta(null, "Uso avanzado con integración parcial.", 4,pregunta1);
            Respuesta respuesta5 = new Respuesta(null, "Uso integral y estratégico.", 5,pregunta1);
            Respuesta respuesta6 = new Respuesta(null, "No lo sé.", 0,pregunta1);
            Collections.addAll(lRespuestas1, respuesta1, respuesta2, respuesta3, respuesta4, respuesta5, respuesta6);
            
            List<Respuesta> lRespuestas2 = new ArrayList<>();
            // Respuestas para modelado de procesos
            Respuesta respuesta7 = new Respuesta(null, "No se han modelado procesos.", 1,pregunta2);
            Respuesta respuesta8 = new Respuesta(null, "Procesos básicos sin estandarización.", 2,pregunta2);
            Respuesta respuesta9 = new Respuesta(null, "Procesos definidos en algunas áreas.", 3,pregunta2);
            Respuesta respuesta10 = new Respuesta(null, "Procesos bien integrados.", 4,pregunta2);
            Respuesta respuesta11 = new Respuesta(null, "Procesos sistematizados y efectivos.", 5,pregunta2);
            Respuesta respuesta12 = new Respuesta(null, "No lo sé.", 0,pregunta2);
            Collections.addAll(lRespuestas2, respuesta7, respuesta8, respuesta9, respuesta10, respuesta11, respuesta12);

            List<Respuesta> lRespuestas3 = new ArrayList<>();
            // Respuestas para uso de datos
            Respuesta respuesta13 = new Respuesta(null, "No se utilizan datos.", 1, pregunta3);
            Respuesta respuesta14 = new Respuesta(null, "Uso básico y no sistemático.", 2, pregunta3);
            Respuesta respuesta15 = new Respuesta(null, "Datos utilizados en algunas decisiones.", 3, pregunta3);
            Respuesta respuesta16 = new Respuesta(null, "Datos integrados regularmente en decisiones estratégicas.", 4, pregunta3);
            Respuesta respuesta17 = new Respuesta(null, "Los datos son la base de todas las decisiones.", 5, pregunta3);
            Respuesta respuesta18 = new Respuesta(null, "No lo sé.", 0, pregunta3);
            Collections.addAll(lRespuestas3, respuesta13, respuesta14, respuesta15, respuesta16, respuesta17, respuesta18);

            List<Respuesta> lRespuestas4 = new ArrayList<>();
            // Respuestas para protocolos
            Respuesta respuesta19 = new Respuesta(null, "No existen protocolos.", 1, pregunta4);
            Respuesta respuesta20 = new Respuesta(null, "Protocolos básicos implementados.", 2, pregunta4);
            Respuesta respuesta21 = new Respuesta(null, "Protocolos moderados con cobertura parcial.", 3, pregunta4);
            Respuesta respuesta22 = new Respuesta(null, "Protocolos avanzados en la mayoría de las áreas.", 4, pregunta4);
            Respuesta respuesta23 = new Respuesta(null, "Protocolos efectivos y actualizados, auditados regularmente.", 5, pregunta4);
            Respuesta respuesta24 = new Respuesta(null, "No lo sé.", 0, pregunta4);
            Collections.addAll(lRespuestas4, respuesta19, respuesta20, respuesta21, respuesta22, respuesta23, respuesta24);

            List<Respuesta> lRespuestas5 = new ArrayList<>();
            // Respuestas para las TIC en el PEI
            Respuesta respuesta25 = new Respuesta(null, "No se mencionan las TIC en el PEI.", 1, pregunta5);
            Respuesta respuesta26 = new Respuesta(null, "Las TIC se mencionan superficialmente.", 2, pregunta5);
            Respuesta respuesta27 = new Respuesta(null, "Las TIC están integradas en algunas áreas del PEI.", 3, pregunta5);
            Respuesta respuesta28 = new Respuesta(null, "Las TIC son un componente estratégico del PEI.", 4, pregunta5);
            Respuesta respuesta29 = new Respuesta(null, "Las TIC son un eje central en la visión y misión del PEI.", 5, pregunta5);
            Respuesta respuesta30 = new Respuesta(null, "No lo sé.", 0, pregunta5);
            Collections.addAll(lRespuestas5, respuesta25, respuesta26, respuesta27, respuesta28, respuesta29, respuesta30);
            
            List<Respuesta> lRespuestas6 = new ArrayList<>();
            // Respuestas para las TIC en otros planes
            Respuesta respuesta31 = new Respuesta(null, "Las TIC no se consideran en otros planes.", 1, pregunta6);
            Respuesta respuesta32 = new Respuesta(null, "Se mencionan en objetivos generales o en secciones limitadas de algunos planes.", 2, pregunta6);
            Respuesta respuesta33 = new Respuesta(null, "Se integran parcialmente en varios planes.", 3, pregunta6);
            Respuesta respuesta34 = new Respuesta(null, "Las TIC son un componente clave en la mayoría de los planes.", 4, pregunta6);
            Respuesta respuesta35 = new Respuesta(null, "Las TIC están integradas en todos los planes de manera coherente.", 5, pregunta6);
            Respuesta respuesta36 = new Respuesta(null, "No lo sé.", 0, pregunta6);
            Collections.addAll(lRespuestas6, respuesta31, respuesta32, respuesta33, respuesta34, respuesta35, respuesta36);
            
            List<Respuesta> lRespuestas7 = new ArrayList<>();
            // Respuestas para acciones TIC
            Respuesta respuesta37 = new Respuesta(null, "No se consideran acciones TIC.", 1, pregunta7);
            Respuesta respuesta38 = new Respuesta(null, "Se mencionan acciones básicas sin metas claras.", 2, pregunta7);
            Respuesta respuesta39 = new Respuesta(null, "Algunas acciones están definidas.", 3, pregunta7);
            Respuesta respuesta40 = new Respuesta(null, "Las TIC son un componente clave con metas claras.", 4, pregunta7);
            Respuesta respuesta41 = new Respuesta(null, "Las TIC son prioritarias con estrategias definidas y monitoreadas.", 5, pregunta7);
            Respuesta respuesta42 = new Respuesta(null, "No lo sé.", 0, pregunta7);
            Collections.addAll(lRespuestas7, respuesta37, respuesta38, respuesta39, respuesta40, respuesta41, respuesta42);
            
            List<Respuesta> lRespuestas8 = new ArrayList<>();
            // Respuestas para recursos financieros
            Respuesta respuesta43 = new Respuesta(null, "No se asignan recursos financieros.", 1, pregunta8);
            Respuesta respuesta44 = new Respuesta(null, "Recursos limitados y sin planificación.", 2, pregunta8);
            Respuesta respuesta45 = new Respuesta(null, "Recursos asignados, pero insuficientes.", 3, pregunta8);
            Respuesta respuesta46 = new Respuesta(null, "Recursos bien gestionados y priorizados.", 4, pregunta8);
            Respuesta respuesta47 = new Respuesta(null, "Gestión eficiente y continua de recursos financieros.", 5, pregunta8);
            Respuesta respuesta48 = new Respuesta(null, "No lo sé.", 0, pregunta8);
            Collections.addAll(lRespuestas8, respuesta43, respuesta44, respuesta45, respuesta46, respuesta47, respuesta48);
            
            List<Respuesta> lRespuestas9 = new ArrayList<>();
            // Respuestas para rendición de cuentas
            Respuesta respuesta49 = new Respuesta(null, "No se realiza rendición.", 1, pregunta9);
            Respuesta respuesta50 = new Respuesta(null, "Rendición básica con información limitada y sin desglose claro.", 2, pregunta9);
            Respuesta respuesta51 = new Respuesta(null, "Rendición parcial con información limitada.", 3, pregunta9);
            Respuesta respuesta52 = new Respuesta(null, "Rendición detallada y periódica.", 4, pregunta9);
            Respuesta respuesta53 = new Respuesta(null, "Rendición transparente, detallada y eficiente.", 5, pregunta9);
            Respuesta respuesta54 = new Respuesta(null, "No lo sé.", 0, pregunta9);
            Collections.addAll(lRespuestas9, respuesta49, respuesta50, respuesta51, respuesta52, respuesta53, respuesta54);

            List<Respuesta> lRespuestas10 = new ArrayList<>();
            // Respuestas para TIC en procesos educativos
            Respuesta respuesta55 = new Respuesta(null, "Las TIC no se consideran en los procesos educativos.", 1, pregunta10);
            Respuesta respuesta56 = new Respuesta(null, "Inclusión básica de TIC en algunos procesos.", 2, pregunta10);
            Respuesta respuesta57 = new Respuesta(null, "Integración moderada de TIC en procesos clave.", 3, pregunta10);
            Respuesta respuesta58 = new Respuesta(null, "Uso avanzado con TIC en múltiples procesos educativos.", 4, pregunta10);
            Respuesta respuesta59 = new Respuesta(null, "Las TIC están plenamente integradas y son esenciales en los procesos educativos.", 5, pregunta10);
            Respuesta respuesta60 = new Respuesta(null, "No lo sé.", 0, pregunta10);
            Collections.addAll(lRespuestas10, respuesta55, respuesta56, respuesta57, respuesta58, respuesta59, respuesta60);

            List<Respuesta> lRespuestas11 = new ArrayList<>();
            // Respuestas para evaluación de procesos
            Respuesta respuesta61 = new Respuesta(null, "No se evalúan los procesos.", 1, pregunta11);
            Respuesta respuesta62 = new Respuesta(null, "Evaluación ocasional sin aplicación de mejoras.", 2, pregunta11);
            Respuesta respuesta63 = new Respuesta(null, "Evaluación periódica con mejoras limitadas.", 3, pregunta11);
            Respuesta respuesta64 = new Respuesta(null, "Evaluación semestral o anual con mejoras documentadas e implementadas.", 4, pregunta11);
            Respuesta respuesta65 = new Respuesta(null, "Evaluación y mejora continua como parte del sistema educativo.", 5, pregunta11);
            Respuesta respuesta66 = new Respuesta(null, "No lo sé.", 0, pregunta11);
            Collections.addAll(lRespuestas11, respuesta61, respuesta62, respuesta63, respuesta64, respuesta65, respuesta66);

            List<Respuesta> lRespuestas12 = new ArrayList<>();
            // Respuestas para estandarización de procesos
            Respuesta respuesta67 = new Respuesta(null, "No existe estandarización.", 1, pregunta12);
            Respuesta respuesta68 = new Respuesta(null, "Algunos procedimientos básicos estandarizados.", 2, pregunta12);
            Respuesta respuesta69 = new Respuesta(null, "Procesos estandarizados en áreas clave.", 3, pregunta12);
            Respuesta respuesta70 = new Respuesta(null, "Procesos estandarizados y optimizados en la mayoría de las áreas.", 4, pregunta12);
            Respuesta respuesta71 = new Respuesta(null, "Estandarización completa y efectiva de todos los procesos TIC.", 5, pregunta12);
            Respuesta respuesta72 = new Respuesta(null, "No lo sé.", 0, pregunta12);
            Collections.addAll(lRespuestas12, respuesta67, respuesta68, respuesta69, respuesta70, respuesta71, respuesta72);

            List<Respuesta> lRespuestas13 = new ArrayList<>();
            // Respuestas para integración de las TIC en el currículum
            Respuesta respuesta73 = new Respuesta(null, "Las TIC no se integran en el currículum.", 1, pregunta13);
            Respuesta respuesta74 = new Respuesta(null, "Integración básica en algunas actividades.", 2, pregunta13);
            Respuesta respuesta75 = new Respuesta(null, "Uso moderado de TIC en asignaturas clave.", 3, pregunta13);
            Respuesta respuesta76 = new Respuesta(null, "Uso avanzado de TIC para transformar prácticas educativas.", 4, pregunta13);
            Respuesta respuesta77 = new Respuesta(null, "Integración total de TIC que transforma el currículum y el aprendizaje.", 5, pregunta13);
            Respuesta respuesta78 = new Respuesta(null, "No lo sé.", 0, pregunta13);
            Collections.addAll(lRespuestas13, respuesta73, respuesta74, respuesta75, respuesta76, respuesta77, respuesta78);

            List<Respuesta> lRespuestas14 = new ArrayList<>();
            // Respuestas para buenas prácticas
            Respuesta respuesta79 = new Respuesta(null, "No se identifican buenas prácticas.", 1, pregunta14);
            Respuesta respuesta80 = new Respuesta(null, "Algunas prácticas se documentan, pero no se sistematizan.", 2, pregunta14);
            Respuesta respuesta81 = new Respuesta(null, "Documentación moderada y compartida en casos puntuales.", 3, pregunta14);
            Respuesta respuesta82 = new Respuesta(null, "Sistematización regular con prácticas compartidas internamente.", 4, pregunta14);
            Respuesta respuesta83 = new Respuesta(null, "Sistematización continua y difusión externa de buenas prácticas.", 5, pregunta14);
            Respuesta respuesta84 = new Respuesta(null, "No lo sé.", 0, pregunta14);
            Collections.addAll(lRespuestas14, respuesta79, respuesta80, respuesta81, respuesta82, respuesta83, respuesta84);

            List<Respuesta> lRespuestas15 = new ArrayList<>();
            // Respuestas para metodologías innovadoras
            Respuesta respuesta85 = new Respuesta(null, "No se utilizan metodologías innovadoras.", 1, pregunta15);
            Respuesta respuesta86 = new Respuesta(null, "Uso básico de metodologías con TIC.", 2, pregunta15);
            Respuesta respuesta87 = new Respuesta(null, "Uso moderado en ciertas asignaturas o áreas curriculares.", 3, pregunta15);
            Respuesta respuesta88 = new Respuesta(null, "Uso avanzado y sistemático de metodologías con TIC.", 4, pregunta15);
            Respuesta respuesta89 = new Respuesta(null, "Uso innovador y transformador de metodologías como ABP o Flipped Classroom que generan impacto en los resultados de aprendizaje.", 5, pregunta15);
            Respuesta respuesta90 = new Respuesta(null, "No lo sé.", 0, pregunta15);
            Collections.addAll(lRespuestas15, respuesta85, respuesta86, respuesta87, respuesta88, respuesta89, respuesta90);

            List<Respuesta> lRespuestas16 = new ArrayList<>();
            // Respuestas para competencia digital
            Respuesta respuesta91 = new Respuesta(null, "Competencia digital muy baja.", 1, pregunta16);
            Respuesta respuesta92 = new Respuesta(null, "Competencia básica en algunos miembros.", 2, pregunta16);
            Respuesta respuesta93 = new Respuesta(null, "Competencia digital moderada en la mayoría.", 3, pregunta16);
            Respuesta respuesta94 = new Respuesta(null, "Competencia avanzada con formación regular.", 4, pregunta16);
            Respuesta respuesta95 = new Respuesta(null, "Competencia digital continua y especializada.", 5, pregunta16);
            Respuesta respuesta96 = new Respuesta(null, "No lo sé.", 0, pregunta16);
            Collections.addAll(lRespuestas16, respuesta91, respuesta92, respuesta93, respuesta94, respuesta95, respuesta96);

            List<Respuesta> lRespuestas17 = new ArrayList<>();
            // Respuestas para resistencia a la adopción de innovaciones
            Respuesta respuesta97 = new Respuesta(null, "Resistencia a la adopción de innovaciones.", 1, pregunta17);
            Respuesta respuesta98 = new Respuesta(null, "Apertura limitada con resistencia ocasional a la adopción de nuevas tecnologías.", 2, pregunta17);
            Respuesta respuesta99 = new Respuesta(null, "Apertura moderada hacia las innovaciones.", 3, pregunta17);
            Respuesta respuesta100 = new Respuesta(null, "Alta disposición y apertura a nuevas tecnologías.", 4, pregunta17);
            Respuesta respuesta101 = new Respuesta(null, "Actitud proactiva y liderazgo en innovación tecnológica.", 5, pregunta17);
            Respuesta respuesta102 = new Respuesta(null, "No lo sé.", 0, pregunta17);
            Collections.addAll(lRespuestas17, respuesta97, respuesta98, respuesta99, respuesta100, respuesta101, respuesta102);
            
            List<Respuesta> lRespuestas18 = new ArrayList<>();
            // Respuestas para ambiente favorable hacia las TIC
            Respuesta respuesta103 = new Respuesta(null, "Ambiente poco favorable con resistencia generalizada.", 1, pregunta18);
            Respuesta respuesta104 = new Respuesta(null, "Ambiente básico con apoyo limitado.", 2, pregunta18);
            Respuesta respuesta105 = new Respuesta(null, "Ambiente moderadamente favorable.", 3, pregunta18);
            Respuesta respuesta106 = new Respuesta(null, "Clima favorable y apoyo activo.", 4, pregunta18);
            Respuesta respuesta107 = new Respuesta(null, "Clima altamente proactivo y motivador hacia la integración de TIC.", 5, pregunta18);
            Respuesta respuesta108 = new Respuesta(null, "No lo sé.", 0, pregunta18);
            Collections.addAll(lRespuestas18, respuesta103, respuesta104, respuesta105, respuesta106, respuesta107, respuesta108);
            
            List<Respuesta> lRespuestas19 = new ArrayList<>();
            // Respuestas para participación y compromiso
            Respuesta respuesta109 = new Respuesta(null, "Baja participación y compromiso.", 1, pregunta19);
            Respuesta respuesta110 = new Respuesta(null, "Participación básica con interés ocasional.", 2, pregunta19);
            Respuesta respuesta111 = new Respuesta(null, "Participación moderada en actividades puntuales.", 3, pregunta19);
            Respuesta respuesta112 = new Respuesta(null, "Participación activa con integración frecuente de TIC.", 4, pregunta19);
            Respuesta respuesta113 = new Respuesta(null, "Participación proactiva y liderazgo en el uso de TIC.", 5, pregunta19);
            Respuesta respuesta114 = new Respuesta(null, "No lo sé.", 0, pregunta19);
            Collections.addAll(lRespuestas19, respuesta109, respuesta110, respuesta111, respuesta112, respuesta113, respuesta114);
            
            List<Respuesta> lRespuestas20 = new ArrayList<>();
            // Respuestas para satisfacción con TIC
            Respuesta respuesta115 = new Respuesta(null, "Baja satisfacción.", 1, pregunta20);
            Respuesta respuesta116 = new Respuesta(null, "Satisfacción básica en actividades puntuales.", 2, pregunta20);
            Respuesta respuesta117 = new Respuesta(null, "Satisfacción moderada en experiencias relevantes.", 3, pregunta20);
            Respuesta respuesta118 = new Respuesta(null, "Alta satisfacción con TIC integradas en el proceso de aprendizaje.", 4, pregunta20);
            Respuesta respuesta119 = new Respuesta(null, "Satisfacción muy alta con experiencias enriquecedoras e innovadoras.", 5, pregunta20);
            Respuesta respuesta120 = new Respuesta(null, "No lo sé.", 0, pregunta20);
            Collections.addAll(lRespuestas20, respuesta115, respuesta116, respuesta117, respuesta118, respuesta119, respuesta120);
            
            List<Respuesta> lRespuestas21 = new ArrayList<>();
            // Respuestas para desarrollo de competencias digitales
            Respuesta respuesta121 = new Respuesta(null, "No se fomenta el desarrollo de competencias digitales.", 1, pregunta21);
            Respuesta respuesta122 = new Respuesta(null, "Actividades básicas y esporádicas.", 2, pregunta21);
            Respuesta respuesta123 = new Respuesta(null, "Desarrollo moderado con evaluación informal ocasional.", 3, pregunta21);
            Respuesta respuesta124 = new Respuesta(null, "Desarrollo avanzado con seguimiento frecuente.", 4, pregunta21);
            Respuesta respuesta125 = new Respuesta(null, "Desarrollo continuo y evaluación integral de competencias digitales.", 5, pregunta21);
            Respuesta respuesta126 = new Respuesta(null, "No lo sé.", 0, pregunta21);
            Collections.addAll(lRespuestas21, respuesta121, respuesta122, respuesta123, respuesta124, respuesta125, respuesta126);

            List<Respuesta> lRespuestas22 = new ArrayList<>();
            // Respuestas para uso de TIC para monitorear el progreso académico
            Respuesta respuesta127 = new Respuesta(null, "No se utilizan TIC para monitorar el progreso académico.", 1, pregunta22);
            Respuesta respuesta128 = new Respuesta(null, "Uso básico con datos generales sobre el desempeño académico.", 2, pregunta22);
            Respuesta respuesta129 = new Respuesta(null, "Monitoreo moderado con información específica enfocada en el progreso académico.", 3, pregunta22);
            Respuesta respuesta131 = new Respuesta(null, "Uso avanzado con seguimiento detallado del progreso académico.", 4, pregunta22);
            Respuesta respuesta132 = new Respuesta(null, "Uso innovador de TIC para personalización y mejora continua del aprendizaje basado en el progreso académico.", 5, pregunta22);
            Respuesta respuesta133 = new Respuesta(null, "No lo sé.", 0, pregunta22);
            Collections.addAll(lRespuestas22, respuesta127, respuesta128, respuesta129, respuesta131, respuesta132, respuesta133);

            List<Respuesta> lRespuestas23 = new ArrayList<>();
            // Respuestas para accesibilidad y equidad
            Respuesta respuesta134 = new Respuesta(null, "No hay accesibilidad ni equidad.", 1, pregunta23);
            Respuesta respuesta135 = new Respuesta(null, "Accesibilidad básica con muchas brechas.", 2, pregunta23);
            Respuesta respuesta136 = new Respuesta(null, "Accesibilidad moderada con esfuerzos por la equidad.", 3, pregunta23);
            Respuesta respuesta137 = new Respuesta(null, "Alta accesibilidad con mejora continua.", 4, pregunta23);
            Respuesta respuesta138 = new Respuesta(null, "Equidad y accesibilidad total para todos los estudiantes.", 5, pregunta23);
            Respuesta respuesta139 = new Respuesta(null, "No lo sé.", 0, pregunta23);
            Collections.addAll(lRespuestas23, respuesta134, respuesta135, respuesta136, respuesta137, respuesta138, respuesta139);

            List<Respuesta> lRespuestas24 = new ArrayList<>();
            // Respuestas para planificación
            Respuesta respuesta140 = new Respuesta(null, "No se realiza planificación.", 1, pregunta24);
            Respuesta respuesta141 = new Respuesta(null, "Planificación básica sin metas claras.", 2, pregunta24);
            Respuesta respuesta142 = new Respuesta(null, "Planificación moderada con objetivos definidos.", 3, pregunta24);
            Respuesta respuesta143 = new Respuesta(null, "Planificación avanzada con estrategias concretas.", 4, pregunta24);
            Respuesta respuesta144 = new Respuesta(null, "Planificación estratégica con monitoreo continuo.", 5, pregunta24);
            Respuesta respuesta145 = new Respuesta(null, "No lo sé.", 0, pregunta24);
            Collections.addAll(lRespuestas24, respuesta140, respuesta141, respuesta142, respuesta143, respuesta144, respuesta145);

            List<Respuesta> lRespuestas25 = new ArrayList<>();
            // Respuestas para monitoreo
            Respuesta respuesta146 = new Respuesta(null, "No se realiza monitoreo.", 1, pregunta25);
            Respuesta respuesta147 = new Respuesta(null, "Monitoreo básico con intervención reactiva y limitada.", 2, pregunta25);
            Respuesta respuesta148 = new Respuesta(null, "Monitoreo regular con mejoras parciales.", 3, pregunta25);
            Respuesta respuesta149 = new Respuesta(null, "Monitoreo avanzado con ajustes continuos.", 4, pregunta25);
            Respuesta respuesta150 = new Respuesta(null, "Monitoreo integral y frecuente con acciones correctivas efectivas.", 5, pregunta25);
            Respuesta respuesta151 = new Respuesta(null, "No lo sé.", 0, pregunta25);
            Collections.addAll(lRespuestas25, respuesta146, respuesta147, respuesta148, respuesta149, respuesta150, respuesta151);

            List<Respuesta> lRespuestas26 = new ArrayList<>();
            // Respuestas para evaluación de impacto
            Respuesta respuesta152 = new Respuesta(null, "No se evalúa el impacto.", 1, pregunta26);
            Respuesta respuesta153 = new Respuesta(null, "Evaluación básica con resultados limitados.", 2, pregunta26);
            Respuesta respuesta154 = new Respuesta(null, "Evaluación moderada con análisis específicos.", 3, pregunta26);
            Respuesta respuesta155 = new Respuesta(null, "Evaluación detallada con resultados significativos.", 4, pregunta26);
            Respuesta respuesta156 = new Respuesta(null, "Evaluación integral con mejoras continuas implementadas.", 5, pregunta26);
            Respuesta respuesta157 = new Respuesta(null, "No lo sé.", 0, pregunta26);
            Collections.addAll(lRespuestas26, respuesta152, respuesta153, respuesta154, respuesta155, respuesta156, respuesta157);

            List<Respuesta> lRespuestas27 = new ArrayList<>();
            // Respuestas para equipamiento
            Respuesta respuesta158 = new Respuesta(null, "Equipamiento muy limitado.", 1, pregunta27);
            Respuesta respuesta159 = new Respuesta(null, "Equipamiento básico con recursos mínimos.", 2, pregunta27);
            Respuesta respuesta160 = new Respuesta(null, "Equipamiento moderado con recursos suficientes.", 3, pregunta27);
            Respuesta respuesta161 = new Respuesta(null, "Equipamiento avanzado con tecnología actualizada.", 4, pregunta27);
            Respuesta respuesta162 = new Respuesta(null, "Equipamiento completo y de vanguardia.", 5, pregunta27);
            Respuesta respuesta163 = new Respuesta(null, "No lo sé.", 0, pregunta27);
            Collections.addAll(lRespuestas27, respuesta158, respuesta159, respuesta160, respuesta161, respuesta162, respuesta163);

            List<Respuesta> lRespuestas28 = new ArrayList<>();
            // Respuestas para conectividad
            Respuesta respuesta164 = new Respuesta(null, "Conectividad muy limitada.", 1, pregunta28);
            Respuesta respuesta165 = new Respuesta(null, "Conectividad básica con interrupciones.", 2, pregunta28);
            Respuesta respuesta166 = new Respuesta(null, "Conectividad moderada con buen acceso.", 3, pregunta28);
            Respuesta respuesta167 = new Respuesta(null, "Conectividad avanzada con redes eficientes.", 4, pregunta28);
            Respuesta respuesta168 = new Respuesta(null, "Conectividad total y robusta.", 5, pregunta28);
            Respuesta respuesta169 = new Respuesta(null, "No lo sé.", 0, pregunta28);
            Collections.addAll(lRespuestas28, respuesta164, respuesta165, respuesta166, respuesta167, respuesta168, respuesta169);

            List<Respuesta> lRespuestas29 = new ArrayList<>();
            // Respuestas para mantenimiento
            Respuesta respuesta170 = new Respuesta(null, "No se realiza mantenimiento.", 1, pregunta29);
            Respuesta respuesta171 = new Respuesta(null, "Soporte básico, reactivo y centrado en resolver problemas inmediatos.", 2, pregunta29);
            Respuesta respuesta172 = new Respuesta(null, "Mantenimiento regular con planes básicos.", 3, pregunta29);
            Respuesta respuesta173 = new Respuesta(null, "Mantenimiento preventivo y avanzado.", 4, pregunta29);
            Respuesta respuesta174 = new Respuesta(null, "Mantenimiento integral y optimizado.", 5, pregunta29);
            Respuesta respuesta175 = new Respuesta(null, "No lo sé.", 0, pregunta29);
            Collections.addAll(lRespuestas29, respuesta170, respuesta171, respuesta172, respuesta173, respuesta174, respuesta175);

            List<Respuesta> lRespuestas30 = new ArrayList<>();
            // Respuestas para uso de TIC en comunicación
            Respuesta respuesta176 = new Respuesta(null, "No se utilizan TIC para la comunicación.", 1, pregunta30);
            Respuesta respuesta177 = new Respuesta(null, "Uso básico con herramientas limitadas, como correo electrónico o mensajería instantánea.", 2, pregunta30);
            Respuesta respuesta178 = new Respuesta(null, "Comunicación moderada y frecuente.", 3, pregunta30);
            Respuesta respuesta179 = new Respuesta(null, "Uso avanzado con canales efectivos.", 4, pregunta30);
            Respuesta respuesta180 = new Respuesta(null, "Comunicación integral y automatizada.", 5, pregunta30);
            Respuesta respuesta181 = new Respuesta(null, "No lo sé.", 0, pregunta30);
            Collections.addAll(lRespuestas30, respuesta176, respuesta177, respuesta178, respuesta179, respuesta180, respuesta181);

            List<Respuesta> lRespuestas31 = new ArrayList<>();
            // Respuestas para participación
            Respuesta respuesta182 = new Respuesta(null, "No se fomenta la participación.", 1, pregunta31);
            Respuesta respuesta183 = new Respuesta(null, "Participación básica con invitaciones aisladas.", 2, pregunta31);
            Respuesta respuesta184 = new Respuesta(null, "Participación moderada en actividades clave.", 3, pregunta31);
            Respuesta respuesta185 = new Respuesta(null, "Participación activa y regular en procesos educativos.", 4, pregunta31);
            Respuesta respuesta186 = new Respuesta(null, "Participación integral con herramientas TIC efectivas.", 5, pregunta31);
            Respuesta respuesta187 = new Respuesta(null, "No lo sé.", 0, pregunta31);
            Collections.addAll(lRespuestas31, respuesta182, respuesta183, respuesta184, respuesta185, respuesta186, respuesta187);

            List<Respuesta> lRespuestas32 = new ArrayList<>();
            // Respuestas para uso de TIC para monitorear desempeño académico y comportamiento conductual
            Respuesta respuesta188 = new Respuesta(null, "No se utilizan TIC para monitorear el desempeño académico ni el comportamiento conductual.", 1, pregunta32);
            Respuesta respuesta189 = new Respuesta(null, "Uso básico con informes limitados sobre desempeño académico y conductual.", 2, pregunta32);
            Respuesta respuesta190 = new Respuesta(null, "Seguimiento moderado con informes específicos tanto del desempeño académico como del comportamiento conductual.", 3, pregunta32);
            Respuesta respuesta191 = new Respuesta(null, "Monitoreo avanzado con retroalimentación frecuente sobre aspectos académicos y conductuales.", 4, pregunta32);
            Respuesta respuesta192 = new Respuesta(null, "Seguimiento integral mediante TIC, incluyendo acciones correctivas y de apoyo basadas en el desempeño académico y conductual.", 5, pregunta32);
            Respuesta respuesta193 = new Respuesta(null, "No lo sé.", 0, pregunta32);
            Collections.addAll(lRespuestas32, respuesta188, respuesta189, respuesta190, respuesta191, respuesta192, respuesta193);

            List<Respuesta> lRespuestas33 = new ArrayList<>();
            // Respuestas para comunicación institucional mediante TIC
            Respuesta respuesta194 = new Respuesta(null, "No hay comunicación institucional mediante TIC.", 1, pregunta33);
            Respuesta respuesta195 = new Respuesta(null, "Comunicación básica y esporádica.", 2, pregunta33);
            Respuesta respuesta196 = new Respuesta(null, "Comunicación moderada con algunos canales efectivos.", 3, pregunta33);
            Respuesta respuesta197 = new Respuesta(null, "Comunicación avanzada con uso de múltiples canales.", 4, pregunta33);
            Respuesta respuesta198 = new Respuesta(null, "Comunicación integral, automatizada y bidireccional.", 5, pregunta33);
            Respuesta respuesta199 = new Respuesta(null, "No lo sé.", 0, pregunta33);
            Collections.addAll(lRespuestas33, respuesta194, respuesta195, respuesta196, respuesta197, respuesta198, respuesta199);

            List<Respuesta> lRespuestas34 = new ArrayList<>();
            // Respuestas para actividades con impacto externo relacionadas con TIC
            Respuesta respuesta200 = new Respuesta(null, "La comunidad educativa no realiza actividades con impacto externo relacionadas con TIC.", 1, pregunta34);
            Respuesta respuesta201 = new Respuesta(null, "Se llevan a cabo acciones básicas y esporádicas de colaboración con actores externos mediante TIC.", 2, pregunta34);
            Respuesta respuesta202 = new Respuesta(null, "Se desarrollan algunas actividades estructuradas con impacto limitado hacia actores externos.", 3, pregunta34);
            Respuesta respuesta203 = new Respuesta(null, "Se implementan colaboraciones activas y proyectos con impacto visible en la comunidad externa.", 4, pregunta34);
            Respuesta respuesta204 = new Respuesta(null, "La comunidad educativa lidera iniciativas innovadoras con TIC que generan un impacto significativo y replicable en el entorno externo.", 5, pregunta34);
            Respuesta respuesta205 = new Respuesta(null, "No lo sé.", 0, pregunta34);
            Collections.addAll(lRespuestas34, respuesta200, respuesta201, respuesta202, respuesta203, respuesta204, respuesta205);

            List<Respuesta> lRespuestas35 = new ArrayList<>();
            // Respuestas para compartir avances y prácticas
            Respuesta respuesta206 = new Respuesta(null, "No se comparten avances ni prácticas.", 1, pregunta35);
            Respuesta respuesta207 = new Respuesta(null, "El compartir es básico y limitado a nivel interno.", 2, pregunta35);
            Respuesta respuesta208 = new Respuesta(null, "Se comparte moderadamente con actores específicos del entorno externo.", 3, pregunta35);
            Respuesta respuesta209 = new Respuesta(null, "Transferencia activa hacia otras comunidades educativas.", 4, pregunta35);
            Respuesta respuesta210 = new Respuesta(null, "Se comparte sistemáticamente con impacto local, regional o nacional.", 5, pregunta35);
            Respuesta respuesta211 = new Respuesta(null, "No lo sé.", 0, pregunta35);
            Collections.addAll(lRespuestas35, respuesta206, respuesta207, respuesta208, respuesta209, respuesta210, respuesta211);

            List<Respuesta> lRespuestas36 = new ArrayList<>();
            // Respuestas para participación en proyectos sociales
            Respuesta respuesta212 = new Respuesta(null, "No participa en proyectos sociales.", 1, pregunta36);
            Respuesta respuesta213 = new Respuesta(null, "Participación básica con acciones limitadas.", 2, pregunta36);
            Respuesta respuesta214 = new Respuesta(null, "Participación moderada en proyectos específicos.", 3, pregunta36);
            Respuesta respuesta215 = new Respuesta(null, "Alta participación con resultados significativos y medibles.", 4, pregunta36);
            Respuesta respuesta216 = new Respuesta(null, "Liderazgo en proyectos sociales con impacto medible y replicable.", 5, pregunta36);
            Respuesta respuesta217 = new Respuesta(null, "No lo sé.", 0, pregunta36);
            Collections.addAll(lRespuestas36, respuesta212, respuesta213, respuesta214, respuesta215, respuesta216, respuesta217);

            pregunta1.setRespuestas(lRespuestas1);
            pregunta2.setRespuestas(lRespuestas2);
            pregunta3.setRespuestas(lRespuestas3);
            pregunta4.setRespuestas(lRespuestas4);
            pregunta5.setRespuestas(lRespuestas5);
            pregunta6.setRespuestas(lRespuestas6);
            pregunta7.setRespuestas(lRespuestas7);
            pregunta8.setRespuestas(lRespuestas8);
            pregunta9.setRespuestas(lRespuestas9);
            pregunta10.setRespuestas(lRespuestas10);
            pregunta11.setRespuestas(lRespuestas11);
            pregunta12.setRespuestas(lRespuestas12);
            pregunta13.setRespuestas(lRespuestas13);
            pregunta14.setRespuestas(lRespuestas14);
            pregunta15.setRespuestas(lRespuestas15);
            pregunta16.setRespuestas(lRespuestas16);
            pregunta17.setRespuestas(lRespuestas17);
            pregunta18.setRespuestas(lRespuestas18);
            pregunta19.setRespuestas(lRespuestas19);
            pregunta20.setRespuestas(lRespuestas20);
            pregunta21.setRespuestas(lRespuestas21);
            pregunta22.setRespuestas(lRespuestas22);
            pregunta23.setRespuestas(lRespuestas23);
            pregunta24.setRespuestas(lRespuestas24);
            pregunta25.setRespuestas(lRespuestas25);
            pregunta26.setRespuestas(lRespuestas26);
            pregunta27.setRespuestas(lRespuestas27);
            pregunta28.setRespuestas(lRespuestas28);
            pregunta29.setRespuestas(lRespuestas29);
            pregunta30.setRespuestas(lRespuestas30);
            pregunta31.setRespuestas(lRespuestas31);
            pregunta32.setRespuestas(lRespuestas32);
            pregunta33.setRespuestas(lRespuestas33);
            pregunta34.setRespuestas(lRespuestas34);
            pregunta35.setRespuestas(lRespuestas35);
            pregunta36.setRespuestas(lRespuestas36);

            List<Pregunta> lPreguntas1 = new ArrayList<>();
            Collections.addAll(lPreguntas1, pregunta1, pregunta2, pregunta3, pregunta4, pregunta5, 
            pregunta6, pregunta7, pregunta8, pregunta9, pregunta10, 
            pregunta11, pregunta12, pregunta13, pregunta14, pregunta15, 
            pregunta16, pregunta17, pregunta18, pregunta19, pregunta20, 
            pregunta21, pregunta22, pregunta23, pregunta24, pregunta25, 
            pregunta26, pregunta27, pregunta28, pregunta29, pregunta30, 
            pregunta31, pregunta32, pregunta33, pregunta34, pregunta35, pregunta36);

            formulario1.setPreguntas(lPreguntas1);

            Cargo cargo1 = new Cargo(null, "Sostenedor",formulario1);
            Cargo cargo2 = new Cargo(null, "Directivo",formulario1);
            Cargo cargo3 = new Cargo(null, "Administrativo",formulario1);
            Cargo cargo4 = new Cargo(null, "Docente",formulario1);
            Cargo cargo5 = new Cargo(null, "Asistente de la educación profesional",formulario1);
            Cargo cargo6 = new Cargo(null, "Asistente de la educación no profesional",formulario1);
            Cargo cargo7 = new Cargo(null, "Estudiante",formulario1);
            Cargo cargo8 = new Cargo(null, "Apoderado",formulario1);
            Cargo cargo9 = new Cargo(null, "Otro",formulario1);

            List<Cargo> lCargos = Arrays.asList(cargo1, cargo2, cargo3, cargo4, cargo5, cargo6, cargo7, cargo8, cargo9);
            for (Cargo cargo: lCargos){
                data_cargo.save(cargo);
            }
            formulario1.setCargos(lCargos);

            data_formulario.save(formulario1);
        }
    }


    public void insertDefaultCategoriaDeMadurez() {
        if (!data_cat_madurez.existsByNombre("Acceso")) {
            data_cat_madurez.save(new CategoriaDeMadurez(null, "Acceso",0f,50f,"La comunidad educativa tiene un uso inicial y limitado de las TIC, con un impacto externo nulo."));
        }
        if (!data_cat_madurez.existsByNombre("Adopcion")) {
            data_cat_madurez.save(new CategoriaDeMadurez(null, "Adopcion",51f,90f,"Las TIC son utilizadas de forma básica y rutinaria, limitada a procesos internos, con una participación externa aún limitada."));
        }
        if (!data_cat_madurez.existsByNombre("Adaptacion")) {
            data_cat_madurez.save(new CategoriaDeMadurez(null, "Adaptacion",91f,135f,"Integración de TIC optimizando procesos y mejorando la eficiencia. Colaboración inicial con actores externos."));
        }
        if (!data_cat_madurez.existsByNombre("Apropiacion")) {
            data_cat_madurez.save(new CategoriaDeMadurez(null, "Apropiacion",136f,184f,"Uso transformador de TIC en prácticas diarias, generando proyectos de impacto significativo en el entorno."));
        }
        if (!data_cat_madurez.existsByNombre("Innovacion")) {
            data_cat_madurez.save(new CategoriaDeMadurez(null, "Innovacion",185f,207.5f,"Creación de procesos innovadores con TIC. La comunidad educativa se convierte en referente externo, impulsando soluciones innovadoras con un impacto medible"));
        }
    }

    public void insertDefaultDimensionesPME() {
        if (!data_dimension_pme.existsByNombre("Gestión Pedagógica")) {
            data_dimension_pme.save(new DimensionPME(null, "Gestión Pedagógica"));
        }
        if (!data_dimension_pme.existsByNombre("Liderazgo")) {
            data_dimension_pme.save(new DimensionPME(null, "Liderazgo"));
        }
        if (!data_dimension_pme.existsByNombre("Convivencia Escolar")) {
            data_dimension_pme.save(new DimensionPME(null, "Convivencia Escolar"));
        }
        if (!data_dimension_pme.existsByNombre("Gestión de Recursos")) {
            data_dimension_pme.save(new DimensionPME(null, "Gestión de Recursos"));
        }
    }

    public void insertDefaultDimensiones() {
        if (!data_dimension.existsByNombre("Gestión de Conocimiento")) {
            data_dimension.save(new Dimension(null, "Gestión de Conocimiento",22.5f,"Evalúa cómo se organizan, gestionan y utilizan los datos y sistemas de información; un indicador alto refleja una organización eficiente y fácil acceso a datos clave, mientras que uno bajo implica desorganización y dificultades para tomar decisiones"));
        }
        if (!data_dimension.existsByNombre("Planificación Estratégica")) {
            data_dimension.save(new Dimension(null, "Planificación Estratégica",30f,"Mide la alineación de las TIC con los planes estratégicos y la gestión de recursos financieros; un indicador alto muestra una integración efectiva de las TIC en la estrategia institucional, mientras que uno bajo refleja desalineación y mala gestión de recursos."));
        }
        if (!data_dimension.existsByNombre("Gestión de Procesos")) {
            data_dimension.save(new Dimension(null, "Gestión de Procesos",15f,"Examina la adaptación, estandarización y evaluación de procesos educativos con TIC; un indicador alto indica procesos bien definidos y mejorados continuamente, mientras que uno bajo refleja procesos desactualizados o ineficientes."));
        }
        if (!data_dimension.existsByNombre("Innovación Educativa")) {
            data_dimension.save(new Dimension(null, "Innovación Educativa",17.5f,"Examina la adaptación, estandarización y evaluación de procesos educativos con TIC; un indicador alto indica procesos bien definidos y mejorados continuamente, mientras que uno bajo refleja procesos desactualizados o ineficientes."));
        }
        if (!data_dimension.existsByNombre("Cultura Organizacional")) {
            data_dimension.save(new Dimension(null, "Cultura Organizacional",17.5f,"Evalúa la alfabetización digital, disposición a la innovación y clima organizacional; un indicador alto refleja una actitud positiva hacia la innovación y alta alfabetización digital, mientras que uno bajo muestra resistencia al cambio y un clima desfavorable."));
        }
        if (!data_dimension.existsByNombre("Experencia del Estudiante")) {
            data_dimension.save(new Dimension(null, "Experencia del Estudiante",30f,"Mide la participación, satisfacción y desarrollo de competencias digitales de los estudiantes; un indicador alto refleja estudiantes comprometidos y con un alto desarrollo digital, mientras que uno bajo indica baja participación y escaso desarrollo de competencias."));
        }
        if (!data_dimension.existsByNombre("Aseguramiento de la Calidad")) {
            data_dimension.save(new Dimension(null, "Aseguramiento de la Calidad",15f,"Examina la planificación, monitoreo y evaluación de los impactos de las TIC; un indicador alto muestra evaluación continua y mejoras basadas en datos de calidad, mientras que uno bajo refleja falta de evaluación e impacto mínimo de las TIC."));
        }
        if (!data_dimension.existsByNombre("Integración de Tecnologías")) {
            data_dimension.save(new Dimension(null, "Integración de Tecnologías",15f,"Evalúa el equipamiento, conectividad, mantenimiento y soporte técnico de la infraestructura tecnológica; un indicador alto muestra infraestructura robusta y bien mantenida, mientras que uno bajo refleja fallas frecuentes y falta de soporte."));
        }
        if (!data_dimension.existsByNombre("Gestión de Comunidad Escolar")) {
            data_dimension.save(new Dimension(null, "Gestión de Comunidad Escolar",27.5f,"Analiza la relación con los apoderados, comunicación institucional y gestión de alumnos mediante TIC; un indicador alto refleja comunicación efectiva con apoderados y una gestión eficiente de estudiantes, mientras que uno bajo indica escasa interacción y gestión limitada."));
        }
        if (!data_dimension.existsByNombre("Impacto en el entorno")) {
            data_dimension.save(new Dimension(null, "Impacto en el entorno",17.5f,"Evalúa la proyección externa, transferencia de conocimiento y participación en proyectos de impacto social; un indicador alto refleja amplia proyección externa y participación activa en proyectos sociales, mientras que uno bajo indica escasa visibilidad y poca transferencia de conocimiento."));
        }
    }

    public void insertDefaultEnfoquesEvaluaciones() {
        if (!data_enfoque_evaluacion.existsByNombre("Madurez interna")) {
            data_enfoque_evaluacion.save(new EnfoqueEvaluacion(null,"Madurez interna",1f ));
        }
        if (!data_enfoque_evaluacion.existsByNombre("Impacto externo")) {
            data_enfoque_evaluacion.save(new EnfoqueEvaluacion(null,"Impacto externo" ,1f));
        }
        if (!data_enfoque_evaluacion.existsByNombre("Ambas categorias")) {
            data_enfoque_evaluacion.save(new EnfoqueEvaluacion(null,"Ambas categorias",1.5f ));
        }
    }

    public void insertDefaultNivelesEducativos() {
        if (!data_nvl_educativo.existsByNombre("Basica")) {
            data_nvl_educativo.save(new NivelEducativo(null, "Basica"));
        }
        if (!data_nvl_educativo.existsByNombre("Media")) {
            data_nvl_educativo.save(new NivelEducativo(null, "Media"));
        }
    }
    
    public void insertDefaultSubdimensiones() {

        Optional<Dimension> dimensionO1 = data_dimension.findById(1L);
        Dimension dimension1 = dimensionO1.orElse(null);

        Optional<Dimension> dimensionO2 = data_dimension.findById(2L);
        Dimension dimension2 = dimensionO2.orElse(null);

        Optional<Dimension> dimensionO3 = data_dimension.findById(3L);
        Dimension dimension3 = dimensionO3.orElse(null);

        Optional<Dimension> dimensionO4 = data_dimension.findById(4L);
        Dimension dimension4 = dimensionO4.orElse(null);

        Optional<Dimension> dimensionO5 = data_dimension.findById(5L);
        Dimension dimension5 = dimensionO5.orElse(null);

        Optional<Dimension> dimensionO6 = data_dimension.findById(6L);
        Dimension dimension6 = dimensionO6.orElse(null);

        Optional<Dimension> dimensionO7 = data_dimension.findById(7L);
        Dimension dimension7 = dimensionO7.orElse(null);

        Optional<Dimension> dimensionO8 = data_dimension.findById(8L);
        Dimension dimension8 = dimensionO8.orElse(null);

        Optional<Dimension> dimensionO9 = data_dimension.findById(9L);
        Dimension dimension9 = dimensionO9.orElse(null);

        Optional<Dimension> dimensionO10 = data_dimension.findById(10L);
        Dimension dimension10 = dimensionO10.orElse(null);

        Optional<EnfoqueEvaluacion> enfoque_evaluacionO1 = data_enfoque_evaluacion.findById(1L);
        EnfoqueEvaluacion enfoque_evaluacion1 = enfoque_evaluacionO1.orElse(null);

        Optional<EnfoqueEvaluacion> enfoque_evaluacionO2 = data_enfoque_evaluacion.findById(2L);
        EnfoqueEvaluacion enfoque_evaluacion2 = enfoque_evaluacionO2.orElse(null);

        Optional<EnfoqueEvaluacion> enfoque_evaluacionO3 = data_enfoque_evaluacion.findById(3L);
        EnfoqueEvaluacion enfoque_evaluacion3 = enfoque_evaluacionO3.orElse(null);

        if (!data_subdimension.existsByNombre("Modelamiento del sistema de información")) {
            data_subdimension.save(new Subdimension(null, "Modelamiento del sistema de información",dimension1,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Modelamiento del proceso de conocimiento")) {
            data_subdimension.save(new Subdimension(null, "Modelamiento del proceso de conocimiento",dimension1,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Toma de decisiones basadas en datos")) {
            data_subdimension.save(new Subdimension(null, "Toma de decisiones basadas en datos",dimension1,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Seguridad y privacidad de la información")) {
            data_subdimension.save(new Subdimension(null, "Seguridad y privacidad de la información",dimension1,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Proyecto Educativo Institucional (PEI)")) {
            data_subdimension.save(new Subdimension(null, "Proyecto Educativo Institucional (PEI)",dimension2,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Otros planes institucionales")) {
            data_subdimension.save(new Subdimension(null, "Otros planes institucionales",dimension2,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Plan de Mejoramiento Educativo (PME)")) {
            data_subdimension.save(new Subdimension(null, "Plan de Mejoramiento Educativo (PME)",dimension2,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Gestión de recursos financieros")) {
            data_subdimension.save(new Subdimension(null, "Gestión de recursos financieros",dimension2,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Rendición financiera")) {
            data_subdimension.save(new Subdimension(null, "Rendición financiera",dimension2,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Desarrollo e implementación de procesos educativos")) {
            data_subdimension.save(new Subdimension(null, "Desarrollo e implementación de procesos educativos",dimension3,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Evaluación y mejora continua de procesos")) {
            data_subdimension.save(new Subdimension(null, "Evaluación y mejora continua de procesos",dimension3,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Estandarización de procedimientos")) {
            data_subdimension.save(new Subdimension(null, "Estandarización de procedimientos",dimension3,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Integración de TIC en el currículum")) {
            data_subdimension.save(new Subdimension(null, "Integración de TIC en el currículum",dimension4,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Sistematización de buenas prácticas")) {
            data_subdimension.save(new Subdimension(null, "Sistematización de buenas prácticas",dimension4,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Metodologías educativas innovadoras")) {
            data_subdimension.save(new Subdimension(null, "Metodologías educativas innovadoras",dimension4,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Alfabetización digital")) {
            data_subdimension.save(new Subdimension(null, "Alfabetización digital",dimension5,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Disposición a la innovación")) {
            data_subdimension.save(new Subdimension(null, "Disposición a la innovación",dimension5,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Clima organizacional")) {
            data_subdimension.save(new Subdimension(null, "Clima organizacional",dimension5,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Participación y compromiso del estudiante")) {
            data_subdimension.save(new Subdimension(null, "Participación y compromiso del estudiante",dimension6,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Satisfacción del estudiante")) {
            data_subdimension.save(new Subdimension(null, "Satisfacción del estudiante",dimension6,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Desarrollo de habilidades digitales")) {
            data_subdimension.save(new Subdimension(null, "Desarrollo de habilidades digitales",dimension6,enfoque_evaluacion2));
        }
        if (!data_subdimension.existsByNombre("Progresión académica")) {
            data_subdimension.save(new Subdimension(null, "Progresión académica",dimension6,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Accesibilidad y equidad")) {
            data_subdimension.save(new Subdimension(null, "Accesibilidad y equidad",dimension6,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Planificación")) {
            data_subdimension.save(new Subdimension(null, "Planificación",dimension7,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Monitoreo y seguimiento")) {
            data_subdimension.save(new Subdimension(null, "Monitoreo y seguimiento",dimension7,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Evaluación del impacto")) {
            data_subdimension.save(new Subdimension(null, "Evaluación del impacto",dimension7,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Equipamiento e infraestructura")) {
            data_subdimension.save(new Subdimension(null, "Equipamiento e infraestructura",dimension8,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Conectividad y redes")) {
            data_subdimension.save(new Subdimension(null, "Conectividad y redes",dimension8,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Mantenimiento y soporte técnico")) {
            data_subdimension.save(new Subdimension(null, "Mantenimiento y soporte técnico",dimension8,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Relación con apoderados")) {
            data_subdimension.save(new Subdimension(null, "Relación con apoderados",dimension9,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Participación de apoderados en procesos educativos")) {
            data_subdimension.save(new Subdimension(null, "Participación de apoderados en procesos educativos",dimension9,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Gestión de alumnos")) {
            data_subdimension.save(new Subdimension(null, "Gestión de alumnos",dimension9,enfoque_evaluacion1));
        }
        if (!data_subdimension.existsByNombre("Comunicación institucional")) {
            data_subdimension.save(new Subdimension(null, "Comunicación institucional",dimension9,enfoque_evaluacion3));
        }
        if (!data_subdimension.existsByNombre("Proyección de la comunidad educativa")) {
            data_subdimension.save(new Subdimension(null, "Proyección de la comunidad educativa",dimension10,enfoque_evaluacion2));
        }
        if (!data_subdimension.existsByNombre("Transferencia de conocimiento")) {
            data_subdimension.save(new Subdimension(null, "Transferencia de conocimiento",dimension10,enfoque_evaluacion2));
        }
        if (!data_subdimension.existsByNombre("Participación en proyectos de impacto social")) {
            data_subdimension.save(new Subdimension(null, "Participación en proyectos de impacto social",dimension10,enfoque_evaluacion3));
        }
    }

    public void insertDefaultSubdimensionesPME() {

        Optional<DimensionPME> dimensionO1 = data_dimension_pme.findById(1L);
        DimensionPME dimension_pme1 = dimensionO1.orElse(null);

        Optional<DimensionPME> dimensionO2 = data_dimension_pme.findById(2L);
        DimensionPME dimension_pme2 = dimensionO2.orElse(null);

        Optional<DimensionPME> dimensionO3 = data_dimension_pme.findById(3L);
        DimensionPME dimension_pme3 = dimensionO3.orElse(null);

        Optional<DimensionPME> dimensionO4 = data_dimension_pme.findById(4L);
        DimensionPME dimension_pme4 = dimensionO4.orElse(null);


        if (!data_subdimension_pme.existsByNombre("Liderazgo del sostenedor")) {
            SubdimensionPME nuevaSubdimensionPME = new SubdimensionPME(null, "Liderazgo del sostenedor", dimension_pme1);
            data_subdimension_pme.save(nuevaSubdimensionPME);
        }

        if (!data_subdimension_pme.existsByNombre("Liderazgo del director")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Liderazgo del director",dimension_pme1));
        }
        if (!data_subdimension_pme.existsByNombre("Planificación y gestión de resultados")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Planificación y gestión de resultados",dimension_pme1));
        }
        if (!data_subdimension_pme.existsByNombre("Gestión curricular")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Gestión curricular",dimension_pme2));
        }
        if (!data_subdimension_pme.existsByNombre("Enseñanza y aprendizaje en el aula")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Enseñanza y aprendizaje en el aula",dimension_pme2));
        }
        if (!data_subdimension_pme.existsByNombre("Formación")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Formación",dimension_pme3));
        }
        if (!data_subdimension_pme.existsByNombre("Convivencia")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Convivencia",dimension_pme3));
        }
        if (!data_subdimension_pme.existsByNombre("Participación y vida ciudadana")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Participación y vida ciudadana",dimension_pme3));
        }
        if (!data_subdimension_pme.existsByNombre("Gestión de personal")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Gestión de personal",dimension_pme4));
        }
        if (!data_subdimension_pme.existsByNombre("Gestión de recursos financieros")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Gestión de recursos financieros",dimension_pme4));
        }
        if (!data_subdimension_pme.existsByNombre("Gestión de recursos educativos")) {
            data_subdimension_pme.save(new SubdimensionPME(null, "Gestión de recursos educativos",dimension_pme4));
        }
    }

    public void insertDefaultTiposInstituciones() {
        if (!data_tipo_institucion.existsByNombre("Publico")) {
            data_tipo_institucion.save(new TipoInstitucion(null, "Publico"));
        }
        if (!data_tipo_institucion.existsByNombre("Privado")) {
            data_tipo_institucion.save(new TipoInstitucion(null, "Privado"));
        }
        if (!data_tipo_institucion.existsByNombre("Particular subvencionada")) {
            data_tipo_institucion.save(new TipoInstitucion(null, "Particular subvencionada"));
        }
    }
}
