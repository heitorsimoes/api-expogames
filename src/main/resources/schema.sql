--
-- PostgreSQL database dump
--

-- Dumped from database version 17.2
-- Dumped by pg_dump version 17.2

-- Started on 2026-11-28 14:01:05

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 222 (class 1259 OID 24601)
-- Name: genero; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.genero (
    id_genero integer NOT NULL,
    rawg_id bigint,
    nome_genero character varying(200)
);


ALTER TABLE public.genero OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 24600)
-- Name: genero_id_genero_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.genero ALTER COLUMN id_genero ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.genero_id_genero_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 220 (class 1259 OID 24591)
-- Name: jogo; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.jogo (
    id_jogo integer NOT NULL,
    rawg_id bigint,
    nome character varying(200),
    descricao character varying(5000),
    imagem character varying(500),
    data_lancamento date,
    desenvolvedor character varying(300)
);


ALTER TABLE public.jogo OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 24608)
-- Name: jogo_genero; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.jogo_genero (
    id_jogo integer NOT NULL,
    id_genero integer NOT NULL
);


ALTER TABLE public.jogo_genero OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 24590)
-- Name: jogo_id_jogo_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.jogo ALTER COLUMN id_jogo ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.jogo_id_jogo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 226 (class 1259 OID 24629)
-- Name: jogo_plataforma; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.jogo_plataforma (
    id_jogo integer,
    id_plataforma integer
);


ALTER TABLE public.jogo_plataforma OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 24622)
-- Name: plataforma; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.plataforma (
    id_plataforma integer NOT NULL,
    rawg_id bigint,
    nome_plataforma character varying(250)
);


ALTER TABLE public.plataforma OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 24621)
-- Name: plataforma_id_plataforma_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.plataforma ALTER COLUMN id_plataforma ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.plataforma_id_plataforma_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 218 (class 1259 OID 24581)
-- Name: usuario; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.usuario (
    id integer NOT NULL,
    nome character varying(100) NOT NULL,
    email character varying(150) NOT NULL,
    telefone character varying(20),
    senha character varying(255) NOT NULL
);


ALTER TABLE public.usuario OWNER TO postgres;

--
-- TOC entry 217 (class 1259 OID 24580)
-- Name: usuario_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.usuario ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.usuario_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 4673 (class 2606 OID 24605)
-- Name: genero genero_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.genero
    ADD CONSTRAINT genero_pkey PRIMARY KEY (id_genero);


--
-- TOC entry 4675 (class 2606 OID 24607)
-- Name: genero genero_rawg_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.genero
    ADD CONSTRAINT genero_rawg_id_key UNIQUE (rawg_id);


--
-- TOC entry 4669 (class 2606 OID 24597)
-- Name: jogo jogo_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo
    ADD CONSTRAINT jogo_pkey PRIMARY KEY (id_jogo);


--
-- TOC entry 4681 (class 2606 OID 24633)
-- Name: jogo_plataforma jogo_plataforma_id_jogo_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo_plataforma
    ADD CONSTRAINT jogo_plataforma_id_jogo_key UNIQUE (id_jogo);


--
-- TOC entry 4683 (class 2606 OID 24635)
-- Name: jogo_plataforma jogo_plataforma_id_plataforma_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo_plataforma
    ADD CONSTRAINT jogo_plataforma_id_plataforma_key UNIQUE (id_plataforma);


--
-- TOC entry 4671 (class 2606 OID 24599)
-- Name: jogo jogo_rawg_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo
    ADD CONSTRAINT jogo_rawg_id_key UNIQUE (rawg_id);


--
-- TOC entry 4677 (class 2606 OID 24626)
-- Name: plataforma plataforma_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.plataforma
    ADD CONSTRAINT plataforma_pkey PRIMARY KEY (id_plataforma);


--
-- TOC entry 4679 (class 2606 OID 24628)
-- Name: plataforma plataforma_rawg_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.plataforma
    ADD CONSTRAINT plataforma_rawg_id_key UNIQUE (rawg_id);


--
-- TOC entry 4665 (class 2606 OID 24589)
-- Name: usuario usuario_email_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_email_key UNIQUE (email);


--
-- TOC entry 4667 (class 2606 OID 24587)
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (id);


--
-- TOC entry 4684 (class 2606 OID 24616)
-- Name: jogo_genero id_genero; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo_genero
    ADD CONSTRAINT id_genero FOREIGN KEY (id_genero) REFERENCES public.genero(id_genero);


--
-- TOC entry 4685 (class 2606 OID 24611)
-- Name: jogo_genero id_jogo; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo_genero
    ADD CONSTRAINT id_jogo FOREIGN KEY (id_jogo) REFERENCES public.jogo(id_jogo);


--
-- TOC entry 4686 (class 2606 OID 24636)
-- Name: jogo_plataforma id_jogo; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo_plataforma
    ADD CONSTRAINT id_jogo FOREIGN KEY (id_jogo) REFERENCES public.jogo(id_jogo);


--
-- TOC entry 4687 (class 2606 OID 24641)
-- Name: jogo_plataforma id_plataforma; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.jogo_plataforma
    ADD CONSTRAINT id_plataforma FOREIGN KEY (id_plataforma) REFERENCES public.plataforma(id_plataforma);


-- Completed on 2026-11-28 14:01:05

--
-- PostgreSQL database dump complete
--

