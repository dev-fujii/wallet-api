package io.github.devfujii.walletapi.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.util.Arrays;

import io.github.devfujii.walletapi.master.Master;
import io.github.devfujii.walletapi.master.TransactionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MasterConfigTest {

	@Test
	@DisplayName("マスターを読めて、最低額が1以上かつ上限が最低額以上である")
	void loadsValidTransferRule() throws IOException {
		var master = new MasterConfig().master();
		var rule = master.transferRule();

		assertThat(rule.minAmount()).isGreaterThanOrEqualTo(1);
		assertThat(rule.maxAmount()).isGreaterThanOrEqualTo(rule.minAmount());
	}

	@Test
	@DisplayName("未定義を除く取引の種類がDBのCHECK制約と一致する")
	void transactionTypesMatchDatabaseConstraint() {
		var names = Arrays.stream(TransactionType.values())
				.filter(type -> type != TransactionType.UNDEFINED)
				.map(TransactionType::name)
				.toList();

		// 取引の種類が変わるとDBで拒否されるため、失敗時はマイグレーションのCHECK制約も見直す。
		assertThat(names).containsExactlyInAnyOrder("DEPOSIT", "TRANSFER_OUT", "TRANSFER_IN");
	}

	@Test
	@DisplayName("壊れたデータを読み込むとIOExceptionになる")
	void rejectsCorruptedData() {
		assertThatThrownBy(() -> Master.load(new byte[] { 1, 2, 3 }))
				.isInstanceOf(IOException.class);
	}

}
