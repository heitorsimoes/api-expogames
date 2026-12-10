package com.expogame.api_expogame.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "jogo")
public class Jogo{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_jogo")
    private Integer idJogo;
	@Column(name = "rawg_id")
	private int rawgId;
	private String nome;
	private String descricao;
	private String imagem;
	@Column(name = "data_lancamento")
	private LocalDate dataLancamento;
	private String desenvolvedor;
	private String slug;

	public Jogo(){
	}

	public int getIdJogo(int idJogo) {
		return this.idJogo;
	}

	public void setRawgId(int rawgId){
		this.rawgId = rawgId;
	}

	public int getRawgId(){
		return this.rawgId;
	}

	public void setNome(String nome){
		this.nome = nome;
	}

	public String getNome(){
		return this.nome;
	}

	public void setDescricao(String descricao){
		this.descricao = descricao;
	}

	public String getDescricao(String descricao){
		return this.descricao;
	}

	public void setImagem(String imagem){
		this.imagem = imagem;
	}

	public String getImagem(){
		return this.imagem;
	}

	public void setDataLancamento(LocalDate dataLancamento){
		this.dataLancamento = dataLancamento;
	}

	public LocalDate getDataLancamento(){
		return this.dataLancamento;
	}

	public void setDesenvolvedor(String desenvolvedor){
		this.desenvolvedor = desenvolvedor;
	}

	public String getDesenvolvedor(){
		return this.desenvolvedor;
	}

	public void setSlug(String slug){
		this.slug = slug;
	}

	public String getSlug(){
		return this.slug;
	}
}