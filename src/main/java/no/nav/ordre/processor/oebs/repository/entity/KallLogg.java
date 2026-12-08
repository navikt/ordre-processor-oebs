package no.nav.ordre.processor.oebs.repository.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Table(name = "XXRTV_ORDRE_PROCESSOR_LOGG", schema = "APPS")
public class KallLogg {

	public static final String RETNING_INN = "INN";
	public static final String RETNING_UT = "UT";

	public static final String TYPE_PLSQL = "PLSQL";
	public static final String TYPE_REST = "REST";
	@Id
	@SequenceGenerator(name = "XXRTV_ORDRE_PROCESSOR_SEQ", sequenceName = "XXRTV_ORDRE_PROCESSOR_SEQ", schema = "XXRTV", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "XXRTV_ORDRE_PROCESSOR_SEQ")
	@Column(name = "KALL_LOGG_ID")
	private Long id;

	@Column(name = "KORRELASJON_ID")
	private String korrelasjonId;

	@Column(name = "TIDSPUNKT")
	private LocalDateTime tidspunkt;

	@Column(name = "TYPE")
	private String type;

	@Column(name = "SYSTEM")
	private String system;

	@Column(name = "KALL_RETNING")
	private String kallRetning;

	@Column(name = "KAFKA_MESSAGE")
	private String message;

	@Column(name = "LOGGINFO")
	private String logginfo;
}
