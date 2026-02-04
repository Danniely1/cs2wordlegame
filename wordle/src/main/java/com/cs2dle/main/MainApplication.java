package com.cs2dle.main;

import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

@SpringBootApplication
public class MainApplication {

	private static final Logger logger = LoggerFactory.getLogger(MainApplication.class);
	BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

	static void main(String[] args) {
		SpringApplication.run(MainApplication.class, args);
	}

	@Bean
	public CommandLineRunner runner(SkinRepository repository) {
		return (args) -> {
			repository.save(new Skin("AK-47 Asiimov", "Covert", "Danger Zone Case",
					"AK-47", "Assault Rifle",
					new ArrayList<>(Arrays.asList("Orange", "Black", "White"))));
			repository.save(new Skin("AK-47 Fire Serpent", "Covert",
					"Operation Bravo Case", "AK-47", "Assault Rifle",
					new ArrayList<>(Arrays.asList("Green", "Blue", "Gold"))));
			repository.save(new Skin("Ak-47 Wild Lotus", "Covert",
					"The St. Marc Collection", "AK-47", "Assault Rifle",
					new ArrayList<>(Arrays.asList("Green", "Orange", "Purple"))));
			repository.save(new Skin("M4A4 Desolate Space", "Classified",
					"Gamma Case", "M4A4", "Assault Rifle",
					new ArrayList<>(Arrays.asList("Blue", "Gray", "White", "Black"))));
			repository.save(new Skin("M4A4 Evil Daimyo", "Restricted", "Falchion Case",
					"M4A4", "Assault Rifle",
					new ArrayList<>(Arrays.asList("Red", "Black"))));
			repository.save(new Skin("AWP Snake Camo", "Mil-Spec", "The Dust Collection",
					"AWP", "Sniper Rifle",
					new ArrayList<>(Arrays.asList("Brown"))));
			repository.save(new Skin("M4A4 Tooth Fairy", "Classified", "Fracture Case",
					"M4A4", "Assault Rifle",
					new ArrayList<>(Arrays.asList("Red", "Black", "White"))));

			String guess = "";
			int lives = 3;

			Skin ans = repository.findById((long)(Math.random() * 7) + 1);
			logger.info(ans.toString());

			while (lives > 0)
			{
				logger.info("Enter a skin name: ");
				guess = reader.readLine();
				Skin skinGuess = repository.findBySkinName(guess);

				if (skinGuess != null)
				{
					if (!skinGuess.equals(ans))
					{
						String result = skinGuess.compare(ans);
						logger.info(result);
						lives--;
					} else
					{
						logger.info("You win!");
						lives = -1;
					}

					logger.info(String.format("Lives Left: %d \n", lives));

				}
			}
		};
	}
}
