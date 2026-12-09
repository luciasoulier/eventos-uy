// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {

    private final static QName _AsistenteYaRegistrado_QNAME = new QName("http://publicar.java.main/", "AsistenteYaRegistrado");
    private final static QName _CodigoInvalido_QNAME = new QName("http://publicar.java.main/", "CodigoInvalido");
    private final static QName _DTAsistente_QNAME = new QName("http://publicar.java.main/", "DTAsistente");
    private final static QName _DTDetalleEdicion_QNAME = new QName("http://publicar.java.main/", "DTDetalleEdicion");
    private final static QName _DTDetalleEvento_QNAME = new QName("http://publicar.java.main/", "DTDetalleEvento");
    private final static QName _DTDetallePatrocinio_QNAME = new QName("http://publicar.java.main/", "DTDetallePatrocinio");
    private final static QName _DTEvento_QNAME = new QName("http://publicar.java.main/", "DTEvento");
    private final static QName _DTInstitucion_QNAME = new QName("http://publicar.java.main/", "DTInstitucion");
    private final static QName _DTRegistro_QNAME = new QName("http://publicar.java.main/", "DTRegistro");
    private final static QName _DTUsuario_QNAME = new QName("http://publicar.java.main/", "DTUsuario");
    private final static QName _DatosVacios_QNAME = new QName("http://publicar.java.main/", "DatosVacios");
    private final static QName _EdicionYaExistente_QNAME = new QName("http://publicar.java.main/", "EdicionYaExistente");
    private final static QName _EmailYNicknameYaExistentes_QNAME = new QName("http://publicar.java.main/", "EmailYNicknameYaExistentes");
    private final static QName _EmailYaExistente_QNAME = new QName("http://publicar.java.main/", "EmailYaExistente");
    private final static QName _EventoYaExistente_QNAME = new QName("http://publicar.java.main/", "EventoYaExistente");
    private final static QName _Fault_QNAME = new QName("http://publicar.java.main/", "Fault");
    private final static QName _IOException_QNAME = new QName("http://publicar.java.main/", "IOException");
    private final static QName _NicknameYaExistente_QNAME = new QName("http://publicar.java.main/", "NicknameYaExistente");
    private final static QName _NoMasCupos_QNAME = new QName("http://publicar.java.main/", "NoMasCupos");
    private final static QName _NoMasCuposPatrocinio_QNAME = new QName("http://publicar.java.main/", "NoMasCuposPatrocinio");
    private final static QName _NombreInstitucionYaExistente_QNAME = new QName("http://publicar.java.main/", "NombreInstitucionYaExistente");
    private final static QName _NombreTipoRegYaExistente_QNAME = new QName("http://publicar.java.main/", "NombreTipoRegYaExistente");
    private final static QName _PatrocinioYaExistente_QNAME = new QName("http://publicar.java.main/", "PatrocinioYaExistente");
    private final static QName _RegistrosSuperan20_QNAME = new QName("http://publicar.java.main/", "RegistrosSuperan20");
    private final static QName _UsuarioIncorrectoMovilExcepcion_QNAME = new QName("http://publicar.java.main/", "UsuarioIncorrectoMovilExcepcion");
    private final static QName _UsuarioOrganizadorMovilExcepcion_QNAME = new QName("http://publicar.java.main/", "UsuarioOrganizadorMovilExcepcion");
    private final static QName _DetalleUsuario_QNAME = new QName("http://publicar.java.main/", "detalleUsuario");
    private final static QName _DtDetalleTipoRegistro_QNAME = new QName("http://publicar.java.main/", "dtDetalleTipoRegistro");

    public ObjectFactory() {
    }

    public AsistenteYaRegistrado createAsistenteYaRegistrado() {
        return new AsistenteYaRegistrado();
    }

    public CodigoInvalido createCodigoInvalido() {
        return new CodigoInvalido();
    }

    public DtAsistente createDtAsistente() {
        return new DtAsistente();
    }

    public DtDetalleEdicion createDtDetalleEdicion() {
        return new DtDetalleEdicion();
    }

    public DtDetalleEvento createDtDetalleEvento() {
        return new DtDetalleEvento();
    }

    public DtDetallePatrocinio createDtDetallePatrocinio() {
        return new DtDetallePatrocinio();
    }

    public DtEvento createDtEvento() {
        return new DtEvento();
    }

    public DtInstitucion createDtInstitucion() {
        return new DtInstitucion();
    }

    public DtRegistro createDtRegistro() {
        return new DtRegistro();
    }

    public DtUsuario createDtUsuario() {
        return new DtUsuario();
    }

    public DatosVacios createDatosVacios() {
        return new DatosVacios();
    }

    public EdicionYaExistente createEdicionYaExistente() {
        return new EdicionYaExistente();
    }

    public EmailYNicknameYaExistentes createEmailYNicknameYaExistentes() {
        return new EmailYNicknameYaExistentes();
    }

    public EmailYaExistente createEmailYaExistente() {
        return new EmailYaExistente();
    }

    public EventoYaExistente createEventoYaExistente() {
        return new EventoYaExistente();
    }

    public Fault createFault() {
        return new Fault();
    }

    public IOException createIOException() {
        return new IOException();
    }

    public NicknameYaExistente createNicknameYaExistente() {
        return new NicknameYaExistente();
    }

    public NoMasCupos createNoMasCupos() {
        return new NoMasCupos();
    }

    public NoMasCuposPatrocinio createNoMasCuposPatrocinio() {
        return new NoMasCuposPatrocinio();
    }

    public NombreInstitucionYaExistente createNombreInstitucionYaExistente() {
        return new NombreInstitucionYaExistente();
    }

    public NombreTipoRegYaExistente createNombreTipoRegYaExistente() {
        return new NombreTipoRegYaExistente();
    }

    public PatrocinioYaExistente createPatrocinioYaExistente() {
        return new PatrocinioYaExistente();
    }

    public RegistrosSuperan20 createRegistrosSuperan20() {
        return new RegistrosSuperan20();
    }

    public UsuarioIncorrectoMovilExcepcion createUsuarioIncorrectoMovilExcepcion() {
        return new UsuarioIncorrectoMovilExcepcion();
    }

    public UsuarioOrganizadorMovilExcepcion createUsuarioOrganizadorMovilExcepcion() {
        return new UsuarioOrganizadorMovilExcepcion();
    }

    public DtDetalleUsuario createDtDetalleUsuario() {
        return new DtDetalleUsuario();
    }

    public DtDetalleTipoRegistro createDtDetalleTipoRegistro() {
        return new DtDetalleTipoRegistro();
    }

    public DtTipoRegistro createDtTipoRegistro() {
        return new DtTipoRegistro();
    }

    public DtEdicion createDtEdicion() {
        return new DtEdicion();
    }

    public LocalDate createLocalDate() {
        return new LocalDate();
    }

    public DtPatrocinio createDtPatrocinio() {
        return new DtPatrocinio();
    }

    public DTEventoArray createDTEventoArray() {
        return new DTEventoArray();
    }

    public DtOrganizador createDtOrganizador() {
        return new DtOrganizador();
    }

    public DTUsuarioArray createDTUsuarioArray() {
        return new DTUsuarioArray();
    }

    public DTEdicionArray createDTEdicionArray() {
        return new DTEdicionArray();
    }

    public DTInstitucionArray createDTInstitucionArray() {
        return new DTInstitucionArray();
    }

    public StringArray createStringArray() {
        return new StringArray();
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "AsistenteYaRegistrado")
    public JAXBElement<AsistenteYaRegistrado> createAsistenteYaRegistrado(AsistenteYaRegistrado value) {
        return new JAXBElement<AsistenteYaRegistrado>(_AsistenteYaRegistrado_QNAME, AsistenteYaRegistrado.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "CodigoInvalido")
    public JAXBElement<CodigoInvalido> createCodigoInvalido(CodigoInvalido value) {
        return new JAXBElement<CodigoInvalido>(_CodigoInvalido_QNAME, CodigoInvalido.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTAsistente")
    public JAXBElement<DtAsistente> createDTAsistente(DtAsistente value) {
        return new JAXBElement<DtAsistente>(_DTAsistente_QNAME, DtAsistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTDetalleEdicion")
    public JAXBElement<DtDetalleEdicion> createDTDetalleEdicion(DtDetalleEdicion value) {
        return new JAXBElement<DtDetalleEdicion>(_DTDetalleEdicion_QNAME, DtDetalleEdicion.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTDetalleEvento")
    public JAXBElement<DtDetalleEvento> createDTDetalleEvento(DtDetalleEvento value) {
        return new JAXBElement<DtDetalleEvento>(_DTDetalleEvento_QNAME, DtDetalleEvento.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTDetallePatrocinio")
    public JAXBElement<DtDetallePatrocinio> createDTDetallePatrocinio(DtDetallePatrocinio value) {
        return new JAXBElement<DtDetallePatrocinio>(_DTDetallePatrocinio_QNAME, DtDetallePatrocinio.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTEvento")
    public JAXBElement<DtEvento> createDTEvento(DtEvento value) {
        return new JAXBElement<DtEvento>(_DTEvento_QNAME, DtEvento.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTInstitucion")
    public JAXBElement<DtInstitucion> createDTInstitucion(DtInstitucion value) {
        return new JAXBElement<DtInstitucion>(_DTInstitucion_QNAME, DtInstitucion.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTRegistro")
    public JAXBElement<DtRegistro> createDTRegistro(DtRegistro value) {
        return new JAXBElement<DtRegistro>(_DTRegistro_QNAME, DtRegistro.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DTUsuario")
    public JAXBElement<DtUsuario> createDTUsuario(DtUsuario value) {
        return new JAXBElement<DtUsuario>(_DTUsuario_QNAME, DtUsuario.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "DatosVacios")
    public JAXBElement<DatosVacios> createDatosVacios(DatosVacios value) {
        return new JAXBElement<DatosVacios>(_DatosVacios_QNAME, DatosVacios.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "EdicionYaExistente")
    public JAXBElement<EdicionYaExistente> createEdicionYaExistente(EdicionYaExistente value) {
        return new JAXBElement<EdicionYaExistente>(_EdicionYaExistente_QNAME, EdicionYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "EmailYNicknameYaExistentes")
    public JAXBElement<EmailYNicknameYaExistentes> createEmailYNicknameYaExistentes(EmailYNicknameYaExistentes value) {
        return new JAXBElement<EmailYNicknameYaExistentes>(_EmailYNicknameYaExistentes_QNAME, EmailYNicknameYaExistentes.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "EmailYaExistente")
    public JAXBElement<EmailYaExistente> createEmailYaExistente(EmailYaExistente value) {
        return new JAXBElement<EmailYaExistente>(_EmailYaExistente_QNAME, EmailYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "EventoYaExistente")
    public JAXBElement<EventoYaExistente> createEventoYaExistente(EventoYaExistente value) {
        return new JAXBElement<EventoYaExistente>(_EventoYaExistente_QNAME, EventoYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "Fault")
    public JAXBElement<Fault> createFault(Fault value) {
        return new JAXBElement<Fault>(_Fault_QNAME, Fault.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "IOException")
    public JAXBElement<IOException> createIOException(IOException value) {
        return new JAXBElement<IOException>(_IOException_QNAME, IOException.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "NicknameYaExistente")
    public JAXBElement<NicknameYaExistente> createNicknameYaExistente(NicknameYaExistente value) {
        return new JAXBElement<NicknameYaExistente>(_NicknameYaExistente_QNAME, NicknameYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "NoMasCupos")
    public JAXBElement<NoMasCupos> createNoMasCupos(NoMasCupos value) {
        return new JAXBElement<NoMasCupos>(_NoMasCupos_QNAME, NoMasCupos.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "NoMasCuposPatrocinio")
    public JAXBElement<NoMasCuposPatrocinio> createNoMasCuposPatrocinio(NoMasCuposPatrocinio value) {
        return new JAXBElement<NoMasCuposPatrocinio>(_NoMasCuposPatrocinio_QNAME, NoMasCuposPatrocinio.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "NombreInstitucionYaExistente")
    public JAXBElement<NombreInstitucionYaExistente> createNombreInstitucionYaExistente(NombreInstitucionYaExistente value) {
        return new JAXBElement<NombreInstitucionYaExistente>(_NombreInstitucionYaExistente_QNAME, NombreInstitucionYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "NombreTipoRegYaExistente")
    public JAXBElement<NombreTipoRegYaExistente> createNombreTipoRegYaExistente(NombreTipoRegYaExistente value) {
        return new JAXBElement<NombreTipoRegYaExistente>(_NombreTipoRegYaExistente_QNAME, NombreTipoRegYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "PatrocinioYaExistente")
    public JAXBElement<PatrocinioYaExistente> createPatrocinioYaExistente(PatrocinioYaExistente value) {
        return new JAXBElement<PatrocinioYaExistente>(_PatrocinioYaExistente_QNAME, PatrocinioYaExistente.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "RegistrosSuperan20")
    public JAXBElement<RegistrosSuperan20> createRegistrosSuperan20(RegistrosSuperan20 value) {
        return new JAXBElement<RegistrosSuperan20>(_RegistrosSuperan20_QNAME, RegistrosSuperan20 .class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "UsuarioIncorrectoMovilExcepcion")
    public JAXBElement<UsuarioIncorrectoMovilExcepcion> createUsuarioIncorrectoMovilExcepcion(UsuarioIncorrectoMovilExcepcion value) {
        return new JAXBElement<UsuarioIncorrectoMovilExcepcion>(_UsuarioIncorrectoMovilExcepcion_QNAME, UsuarioIncorrectoMovilExcepcion.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "UsuarioOrganizadorMovilExcepcion")
    public JAXBElement<UsuarioOrganizadorMovilExcepcion> createUsuarioOrganizadorMovilExcepcion(UsuarioOrganizadorMovilExcepcion value) {
        return new JAXBElement<UsuarioOrganizadorMovilExcepcion>(_UsuarioOrganizadorMovilExcepcion_QNAME, UsuarioOrganizadorMovilExcepcion.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "detalleUsuario")
    public JAXBElement<DtDetalleUsuario> createDetalleUsuario(DtDetalleUsuario value) {
        return new JAXBElement<DtDetalleUsuario>(_DetalleUsuario_QNAME, DtDetalleUsuario.class, null, value);
    }

    @XmlElementDecl(namespace = "http://publicar.java.main/", name = "dtDetalleTipoRegistro")
    public JAXBElement<DtDetalleTipoRegistro> createDtDetalleTipoRegistro(DtDetalleTipoRegistro value) {
        return new JAXBElement<DtDetalleTipoRegistro>(_DtDetalleTipoRegistro_QNAME, DtDetalleTipoRegistro.class, null, value);
    }

}
