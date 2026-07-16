package examen;

import java.util.ArrayList;
import java.util.Scanner;

import java.net.http.*;
import java.net.URI;
import org.json.*;
public class tema2 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		ArrayList<String> nombre = new ArrayList<>();
		ArrayList<Integer> suscriptores = new ArrayList<>();
		int opcion;

		do {
			System.out.println("=====MENU=====");
			System.out.println("1-Agregar streamer");
			System.out.println("2-Modificar suscriptores");
			System.out.println("3-Ordenar por suscriptores");
			System.out.println("4-Mostrar top 3");
			System.out.println("5-Consultar al community manager AI");
			System.out.println("6-Salir");
			System.out.print("Seleccione una opcion: ");
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
			case 1:
				AgregarStreamer(nombre, suscriptores);
				break;
			case 2:
				Modificarsuscriptores(nombre, suscriptores);
				break;
			case 3:
				ordenarPorInsercion(nombre, suscriptores);
				break;
			case 4:
				Mostrartop3(nombre, suscriptores);
				break;
			case 5:
				try {
					Consultaralcommunitymanager(null);
				} catch (Exception e) {
					
					e.printStackTrace();
				}
				break;
			case 6:
				System.out.println("Programa finalizado");
				break;
			default:
				System.out.println("Opcion invalida");
			}
		} while (opcion != 6);
	}

	public static void AgregarStreamer(ArrayList<String> nombres, ArrayList<Integer> suscriptores) {
		System.out.print("Nombre: ");
		String nombre = sc.nextLine();
		int subs;
		do {
			System.out.print("Cantidad de suscriptores: ");
			subs = sc.nextInt();
		} while (subs < 0);
		sc.nextLine();

		nombres.add(nombre);
		suscriptores.add(subs);
		System.out.println("Streamer agregado con éxito.");
	}

	public static void Modificarsuscriptores(ArrayList<String> nombres, ArrayList<Integer> suscriptores) {
		System.out.print("Nombre del streamer a modificar: ");
		String nombre = sc.nextLine();
		int pos = nombres.indexOf(nombre);

		if (pos != -1) {
			int nuevo;
			do {
				System.out.print("Nueva cantidad de suscriptores: ");
				nuevo = sc.nextInt();
			} while (nuevo < 0);
			sc.nextLine();

			suscriptores.set(pos, nuevo);
			System.out.println("Suscriptores actualizados.");
		} else {
			System.out.println("Streamer no encontrado.....");
		}
	}

	public static void ordenarPorInsercion(ArrayList<String> nombres, ArrayList<Integer> suscriptores) {
		for (int i = 1; i < suscriptores.size(); i++) {
			int subAux = suscriptores.get(i);
			String nomAux = nombres.get(i);
			int j = i - 1;

			while (j >= 0 && suscriptores.get(j) < subAux) {
				suscriptores.set(j + 1, suscriptores.get(j));
				nombres.set(j + 1, nombres.get(j));
				j--;
			}
			suscriptores.set(j + 1, subAux);
			nombres.set(j + 1, nomAux);

		}
		System.out.println("Ranking ordenado de mayor a menor." + suscriptores);
	}

	public static void Mostrartop3(ArrayList<String> nombres, ArrayList<Integer> suscriptores) {
		ordenarPorInsercion(nombres, suscriptores);
		int limite = Math.min(3, nombres.size());

		if (limite == 0) {
			System.out.println("No hay streamers cargados.");
			return;
		}

		System.out.println("--- TOP 3 STREAMERS ---");
		for (int i = 0; i < limite; i++) {
			System.out.println((i + 1) + "° " + nombres.get(i) + " - " + suscriptores.get(i) + " suscriptores");
		}
	}

	  static String Consultaralcommunitymanager(ArrayList<JSONObject> historial) throws Exception {

		  JSONArray mensajes = new JSONArray();
	        for (JSONObject msg : historial) {
	            mensajes.put(msg);
	        }

	        String requestBody = new JSONObject()
	                .put("model", "llama-3.3-70b-versatile")
	                .put("max_tokens", 1000)
	                .put("messages", mensajes)
	                .toString();

	        HttpClient client = HttpClient.newHttpClient();
	        HttpRequest request = HttpRequest.newBuilder()
	                .uri(URI.create("https://api.groq.com/openai/v1/chat/completions"))
	                .header("Authorization", "Bearer " + System.getenv("GROQ_API_KEY"))
	                .header("Content-Type", "application/json")
	                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
	                .build();
	        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
	        JSONObject json = new JSONObject(response.body());
	        return json.getJSONArray("choices")
	                   .getJSONObject(0)
	                   .getJSONObject("message")
	                   .getString("content");
	    }
		
	
		}



