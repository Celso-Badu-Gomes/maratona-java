package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.chrono.JapaneseDate;
import java.util.Map;

public class Aula128ZonasDateTime {
	public static void main(String[] args) {
		Map<String, String>shorsIds = ZoneId.SHORT_IDS;
		//zonas disponiveis 
		System.out.println(shorsIds);
		//zona locla de meu sistema
		System.out.println(ZoneId.systemDefault());
		//outros metodos
		ZoneId toquioZone = ZoneId.of("Asia/Tokyo");
		System.out.println(toquioZone);
		
		LocalDateTime now = LocalDateTime.now();
		System.out.println(now);
		
		//adicionar zona ao local
		ZonedDateTime zoneIdDateTime = now.atZone(toquioZone);
		System.out.println(zoneIdDateTime);
		
		Instant nowInstant = Instant.now();
		System.out.println(nowInstant);
		//pegar o horario atual da zona
		ZonedDateTime zonaDateTime1 = nowInstant.atZone(toquioZone);
		System.out.println(zonaDateTime1);
		
		System.out.println(ZoneOffset.MIN);
		System.out.println(ZoneOffset.MAX);
		
		ZoneOffset offsetManaus = ZoneOffset.of("-04:00");
		OffsetDateTime offsetDateTime = now.atOffset(offsetManaus);
		System.out.println(offsetDateTime);
		
		//pegando a data japonesa instantania
		JapaneseDate japaneseDate = JapaneseDate.from(LocalDate.now());
		System.out.println(japaneseDate);
		LocalDate meijiEraLocalDate = LocalDate.of(1900, 2, 1);
		JapaneseDate meijiEra = JapaneseDate.from(meijiEraLocalDate);
		System.out.println(meijiEra);
		System.out.println(meijiEra);
	
	}
}
