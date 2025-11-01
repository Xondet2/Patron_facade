package Facade;

public class Cinema_system {
	// ============================================
	// SUBSISTEMA 1: LightingSystem.java
	// ============================================

	/**
	 * Subsistema que controla la iluminacion del cine
	 */
	class LightingSystem {
	    
	    public void dimLights() {
	        System.out.println("[Sistema de Iluminacion] Bajando intensidad de luces...");
	    }
	    
	    public void turnOffLights() {
	        System.out.println("[Sistema de Iluminacion] Apagando luces...");
	    }
	    
	    public void turnOnLights() {
	        System.out.println("[Sistema de Iluminacion] Encendiendo luces...");
	    }
	    
	    public void setMoodLighting() {
	        System.out.println("[Sistema de Iluminacion] Configurando iluminacion ambiental...");
	    }
	}

	// ============================================
	// SUBSISTEMA 2: SoundSystem.java
	// ============================================

	/**
	 * Subsistema que controla el audio del cine
	 */
	class SoundSystem {
	    
	    public void turnOn() {
	        System.out.println("[Sistema de Audio] Encendiendo sistema de sonido...");
	    }
	    
	    public void setVolume(int level) {
	        System.out.println("[Sistema de Audio] Ajustando volumen a: " + level);
	    }
	    
	    public void setSurroundSound() {
	        System.out.println("[Sistema de Audio] Activando sonido envolvente 7.1...");
	    }
	    
	    public void turnOff() {
	        System.out.println("[Sistema de Audio] Apagando sistema de sonido...");
	    }
	}

	// ============================================
	// SUBSISTEMA 3: ProjectorSystem.java
	// ============================================

	/**
	 * Subsistema que controla el proyector
	 */
	class ProjectorSystem {
	    
	    public void turnOn() {
	        System.out.println("[Sistema de Proyeccion] Encendiendo proyector...");
	    }
	    
	    public void setInputSource(String source) {
	        System.out.println("[Sistema de Proyeccion] Configurando fuente de entrada: " + source);
	    }
	    
	    public void setWideScreenMode() {
	        System.out.println("[Sistema de Proyeccion] Configurando modo pantalla ancha...");
	    }
	    
	    public void turnOff() {
	        System.out.println("[Sistema de Proyeccion] Apagando proyector...");
	    }
	}

	// ============================================
	// SUBSISTEMA 4: ScreenSystem.java
	// ============================================

	/**
	 * Subsistema que controla la pantalla
	 */
	class ScreenSystem {
	    
	    public void lower() {
	        System.out.println("[Sistema de Pantalla] Bajando pantalla...");
	    }
	    
	    public void raise() {
	        System.out.println("[Sistema de Pantalla] Subiendo pantalla...");
	    }
	}

	// ============================================
	// SUBSISTEMA 5: StreamingService.java
	// ============================================

	/**
	 * Subsistema que controla el servicio de streaming
	 */
	class StreamingService {
	    
	    public void connect() {
	        System.out.println("[Servicio de Streaming] Conectando a la plataforma...");
	    }
	    
	    public void login(String username) {
	        System.out.println("[Servicio de Streaming] Iniciando sesion como: " + username);
	    }
	    
	    public void loadMovie(String movieTitle) {
	        System.out.println("[Servicio de Streaming] Cargando pelicula: " + movieTitle);
	    }
	    
	    public void play() {
	        System.out.println("[Servicio de Streaming] Reproduciendo contenido...");
	    }
	    
	    public void stop() {
	        System.out.println("[Servicio de Streaming] Deteniendo reproduccion...");
	    }
	    
	    public void disconnect() {
	        System.out.println("[Servicio de Streaming] Desconectando del servicio...");
	    }
	}

	// ============================================
	// FACADE: CinemaFacade.java
	// ============================================

	/**
	 * Fachada que proporciona una interfaz simplificada
	 * para controlar todos los subsistemas del cine
	 */
	class CinemaFacade {
	    
	    // Referencias a los subsistemas
	    private LightingSystem lightingSystem;
	    private SoundSystem soundSystem;
	    private ProjectorSystem projectorSystem;
	    private ScreenSystem screenSystem;
	    private StreamingService streamingService;
	    
	    /**
	     * Constructor que inicializa todos los subsistemas
	     */
	    public CinemaFacade() {
	        this.lightingSystem = new LightingSystem();
	        this.soundSystem = new SoundSystem();
	        this.projectorSystem = new ProjectorSystem();
	        this.screenSystem = new ScreenSystem();
	        this.streamingService = new StreamingService();
	    }
	    
	    /**
	     * Metodo simplificado para iniciar una pelicula
	     * Coordina todos los subsistemas necesarios
	     */
	    public void watchMovie(String movieTitle) {
	        System.out.println("\n=== Preparando sala de cine para ver: " + movieTitle + " ===\n");
	        
	        // Configurar pantalla
	        screenSystem.lower();
	        
	        // Configurar iluminacion
	        lightingSystem.dimLights();
	        
	        // Configurar proyector
	        projectorSystem.turnOn();
	        projectorSystem.setInputSource("Streaming");
	        projectorSystem.setWideScreenMode();
	        
	        // Configurar audio
	        soundSystem.turnOn();
	        soundSystem.setVolume(8);
	        soundSystem.setSurroundSound();
	        
	        // Iniciar streaming
	        streamingService.connect();
	        streamingService.login("usuario_cine");
	        streamingService.loadMovie(movieTitle);
	        streamingService.play();
	        
	        System.out.println("\n=== Disfruta de la pelicula ===\n");
	    }
	    
	    /**
	     * Metodo simplificado para finalizar la pelicula
	     * Apaga todos los sistemas en orden
	     */
	    public void endMovie() {
	        System.out.println("\n=== Finalizando sesion de cine ===\n");
	        
	        // Detener streaming
	        streamingService.stop();
	        streamingService.disconnect();
	        
	        // Apagar sistemas
	        projectorSystem.turnOff();
	        soundSystem.turnOff();
	        
	        // Restaurar iluminacion
	        lightingSystem.turnOnLights();
	        
	        // Subir pantalla
	        screenSystem.raise();
	        
	        System.out.println("\n=== Sala de cine lista para la proxima funcion ===\n");
	    }
	    
	    /**
	     * Metodo para modo pausa (mantiene sistemas activos)
	     */
	    public void pauseMovie() {
	        System.out.println("\n=== Pausando pelicula ===\n");
	        streamingService.stop();
	        lightingSystem.setMoodLighting();
	        soundSystem.setVolume(3);
	        System.out.println("\n=== Pausa activada ===\n");
	    }
	}

	// ============================================
	// CLIENTE: Main.java
	// ============================================

	/**
	 * Clase principal que demuestra el uso del patron Facade
	 */
	public class Main {
	    
	    public static void main(String[] args) {
	        
	        // Crear la fachada del cine
	        CinemaFacade cinema = new CinemaFacade();
	        
	        // Caso 1: Ver una pelicula completa
	        cinema.watchMovie("El Senor de los Anillos");
	        
	        // Simular tiempo de visualizacion
	        simulateDelay(2);
	        
	        // Pausar la pelicula
	        cinema.pauseMovie();
	        
	        // Simular pausa
	        simulateDelay(1);
	        
	        // Finalizar la pelicula
	        cinema.endMovie();
	        
	        System.out.println("\n" + "=".repeat(50));
	        System.out.println("PATRON FACADE IMPLEMENTADO CORRECTAMENTE");
	        System.out.println("=".repeat(50));
	        System.out.println("\nVentajas demostradas:");
	        System.out.println("- Interfaz simplificada para el cliente");
	        System.out.println("- Ocultacion de la complejidad de subsistemas");
	        System.out.println("- Facil mantenimiento y extension");
	    }
	    
	    /**
	     * Metodo auxiliar para simular tiempo de espera
	     */
	    private static void simulateDelay(int seconds) {
	        try {
	            Thread.sleep(seconds * 1000);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }
	}
}

