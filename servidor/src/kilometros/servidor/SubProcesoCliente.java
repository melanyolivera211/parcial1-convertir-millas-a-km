package kilometros.servidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import kilometros.modelo.CalculoKmAMillas;
import kilometros.vistas.VentanaPrincipal;

public class SubProcesoCliente extends Thread {
    private Socket cliente;
    private String ip;
    private VentanaPrincipal ventana;

    public SubProcesoCliente(Socket cliente, VentanaPrincipal v) {
        this.cliente = cliente;
        this.ip = cliente.getInetAddress().getHostAddress();
        this.ventana = v;
    }

    @Override
    public void run() {
        try (DataInputStream input = new DataInputStream(cliente.getInputStream());
             DataOutputStream output = new DataOutputStream(cliente.getOutputStream())) {

            while (!cliente.isClosed()) {
                String msg = "Esperando KILÓMETROS...";
                System.out.println(log() + msg);
                ventana.getCajaLog().append(log() + msg + "\n");

                float km = input.readFloat();
                msg = "KILÓMETROS RECIBIDOS: " + km + " km";
                System.out.println(log() + msg);
                ventana.getCajaLog().append(log() + msg + "\n");

                CalculoKmAMillas calculo = new CalculoKmAMillas(km);
                CalculoKmAMillas.Resultado res = calculo.getResultado();

                output.writeFloat(res.resultado);
                output.writeUTF(res.mensaje);
                output.flush();

                msg = "RESPUESTA ENVIADA -> Millas: " + res.resultado + " | Mensaje: " + res.mensaje;
                System.out.println(log() + msg);
                ventana.getCajaLog().append(log() + msg + "\n");
            }
        } catch (EOFException ex) {
            String msg = "Cliente " + ip + " se ha desconectado.";
            System.out.println(log() + msg);
            ventana.getCajaLog().append(log() + msg + "\n");
        } catch (IOException ex) {
            String msg = "Finalizó o interrumpió la conexión con el cliente " + ip;
            System.out.println(log() + msg);
            ventana.getCajaLog().append(log() + msg + "\n");
        } finally {
            ServidorTcp.listaDeClientes.remove(ip);
            try {
                if (cliente != null && !cliente.isClosed()) {
                    cliente.close();
                }
            } catch (IOException e) {
                // Ignore
            }
        }
    }

    public String log() {
        SimpleDateFormat f = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss a");
        return ip + " -> " + f.format(new Date()) + " - ";
    }

    public Socket getCliente() {
        return cliente;
    }
}
