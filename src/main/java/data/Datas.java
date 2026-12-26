package data;
import java.time.*;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.time.format.DateTimeFormatter;

import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Datas {

    private static final DateTimeFormatter BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final LocalDate NOW = LocalDate.now();


    public static void main(String[] args){

        // agora, do relógio da máquina
        LocalDate hoje = LocalDate.now();

        // especifica
        LocalDate natal = LocalDate.of(2026, 12, 25);
        LocalDateTime reuniao = LocalDateTime.of(2026, 12, 25, 14, 30);

        // texto
        LocalDate lida = LocalDate.parse("2026-12-25");

        System.out.println(reuniao.getDayOfWeek().toString());

        // modificar
        // imutavel XXX
        hoje.plusDays(7);
        System.out.println(hoje);

        // correto
        hoje = hoje.plusDays(7);
        System.out.println("atualizado: "+hoje);
        hoje = hoje.plusYears(1);
        System.out.println("atualizado: "+hoje);

        LocalDate x = LocalDate.now().plusMonths(1).withDayOfMonth(1).minusDays(1);
        System.out.println("X: "+x);

        LocalDate a = LocalDate.of(2026, 12, 24);
        LocalDate b = LocalDate.of(2026, 12, 31);

        System.out.println(a.isBefore(b));
        System.out.println(a.isAfter(b));
        System.out.println(a.isEqual(b));

        LocalDate teste = LocalDate.now();
        System.out.println("hoje: "+teste+ "dia: " +teste.getDayOfWeek());

        LocalDate ani = LocalDate.of(2027, 9, 12);
        System.out.println("dia da semana: "+ani.getDayOfWeek().toString());

        LocalDate dataHoje = LocalDate.now();

        LocalDate apos45 = dataHoje.plusDays(45);
        System.out.println("apos 45 dias: "+apos45);

        System.out.println("primeiro dia: "+(dataHoje.withDayOfMonth(1).getDayOfMonth() + " ultimo dia: "+dataHoje.lengthOfMonth()));
        System.out.println("primeiro dia: "+(dataHoje.with(TemporalAdjusters.firstDayOfMonth()).getDayOfMonth() +
                " ultimo dia: "+dataHoje.with(TemporalAdjusters.lastDayOfMonth()).getDayOfMonth()));

        List<LocalDate> lista = new ArrayList<>(List.of(
                LocalDate.of(2025, 2, 20),
                LocalDate.of(2029, 2, 10),
                LocalDate.of(2019, 2, 11),
                LocalDate.of(2027, 2, 9),
                LocalDate.of(2020, 2, 2)
                ));

        lista.sort(Comparator.naturalOrder());
        List<LocalDate> lista2 = lista.stream().filter(d -> d.isBefore(LocalDate.now())).toList();

        System.out.println("ordenado: ");
        lista.forEach(System.out::println);
        System.out.println("ordenado 2: ");
        lista2.forEach(System.out::println);


        lista.stream().filter(d -> d.isAfter(dataHoje)).toList();
        System.out.println("filtrado: ");
        lista.forEach(System.out::println);

        LocalDate retirada = LocalDate.of(2026, 11, 10);
        LocalDate hojee = LocalDate.of(2026, 12, 24);

        long dias = ChronoUnit.DAYS.between(retirada, hojee);
        System.out.println("diferença: "+dias);

        long semanas = ChronoUnit.WEEKS.between(retirada, hojee);
        System.out.println("semanas: "+semanas);

        long meses = ChronoUnit.MONTHS.between(retirada, hoje);
        System.out.println("semanas: "+meses);

        Period p = Period.between(retirada, hojee);

        p.getYears();
        long m = p.getMonths();
        long d = p.getDays();
        System.out.println("m: "+ m +" - d: "+d+ "- obj: "+p);

        LocalDate nascimento = LocalDate.of(2003, 9, 12);
        int idade = Period.between(nascimento, LocalDate.now()).getYears();  // 23

        LocalDate dataPrazo = LocalDate.now();

        LocalDate vence = dataPrazo.plus(Period.ofDays(15));
        LocalDate renova = dataPrazo.plus(Period.ofMonths(1));

        Period prazoContrato = Period.of(1, 2, 15); // 1 ano, 2 meses e 15 dias
        System.out.println("prazo: "+prazoContrato);
        LocalDate venceContrato = hoje.plus(prazoContrato);
        System.out.println("vence: "+venceContrato);

        LocalDate aniversario = LocalDate.of(2027, 9, 5);
        Long diferenca = ChronoUnit.DAYS.between(hojee, aniversario);
        System.out.println("resultado: "+diferenca);

        Period anosMesesDias = Period.between(nascimento, hojee);
        long anosT = anosMesesDias.getYears();
        long mesesT = anosMesesDias.getMonths();
        long diasT = anosMesesDias.getDays();

        long diasTotal = ChronoUnit.DAYS.between(nascimento, hojee);
        System.out.println("resultado chronounit: "+diasTotal);

        LocalTime estudoInicio = LocalTime.of(9, 12);
        LocalTime estudoFim = LocalTime.of(14, 48);
        Duration estudoTotal = Duration.between(estudoInicio, estudoFim);
        String formatado = String.format("%dh%02dm",
                    estudoTotal.toHours(),
                estudoTotal.toMinutesPart()
                );
        System.out.println("estudo diff: "+formatado);


        LocalDate dataEmprestimo = LocalDate.of(2026, 11, 28);
        LocalDate prazoDev = dataEmprestimo.plusDays(14);

        long atraso = ChronoUnit.DAYS.between(prazoDev, LocalDate.of(2026, 12, 5));
        long apuracao = Math.max(0, atraso);

        System.out.println("devolução: "+prazoDev);
        System.out.println("atraso: "+apuracao);

        // FORMATAÇÃO

        DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate hoje3 = LocalDate.of(2026, 12, 26);
        String texto = hoje3.format(br);
        LocalDate dataHojeF = LocalDate.parse("26/12/2026", br);
        System.out.println("texto: "+texto);


        LocalDate hoje5 = LocalDate.now();
        DateTimeFormatter extenso =
                DateTimeFormatter.ofPattern("EEEE, d 'de' MM 'de' yyyy", Locale.of("pt", "BR"));

        String dataFormatada = hoje5.format(extenso);
        System.out.println("extenso: " + dataFormatada);

        // EXER
        DateTimeFormatter paraHorario = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime formatoBr = LocalDateTime.parse("26/12/2026 18:00", paraHorario);

        DateTimeFormatter sPadrao = DateTimeFormatter.ofPattern("dd/mm/yyyy HH:mm");
        System.out.println("Spadrao: "+formatoBr.format(sPadrao));


        System.out.println("padrao: "+formatoBr.format(paraHorario));


        DateTimeFormatter ext = DateTimeFormatter.ofPattern(
                "EEEE, d 'de' MMMM 'de' yyyy", Locale.of("pt", "BR")
        );
        String formatoExt = NOW.format(ext);
        System.out.println("ext: "+formatoExt);

        String txtData = "05/09/2027";
        String parseada = LocalDate.parse(txtData, BR).getDayOfWeek().toString();
        System.out.println("parseada: "+parseada);

        LocalTime time = LocalTime.of(9, 12);
        DateTimeFormatter formatarHora = DateTimeFormatter.ofPattern(
                "HH:mm"
        );
        System.out.println("hora: "+time.format(formatarHora));

        String dataOutroFormato = "2026-12-26";
        DateTimeFormatter formatErrado = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataFmt = LocalDate.parse(dataOutroFormato, formatErrado);
        System.out.println("Formato: "+dataFmt.format(formatErrado));





    }



}
