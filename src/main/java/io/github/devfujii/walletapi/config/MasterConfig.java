package io.github.devfujii.walletapi.config;

import java.io.IOException;
import java.io.InputStream;

import io.github.devfujii.walletapi.master.Master;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MasterConfig {

	// 送金の上限が分からないまま動かさないため、読み込みに失敗したら起動を止める。
	@Bean
	public Master master() throws IOException {
		try (InputStream input = MasterConfig.class.getResourceAsStream("/master/master.bytes")) {
			if (input == null) {
				throw new IllegalStateException("マスターファイルが見つかりません: /master/master.bytes");
			}
			return Master.load(input.readAllBytes());
		}
	}
}
