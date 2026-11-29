package view;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;

// Junta as 5 telas de cadastro em abas
public class TelaCadastros extends BorderPane {

    public TelaCadastros() {
        TelaCursos cursos = new TelaCursos();
        TelaDisciplinas disciplinas = new TelaDisciplinas();
        TelaProfessores professores = new TelaProfessores();
        TelaAlunos alunos = new TelaAlunos();
        TelaTurmas turmas = new TelaTurmas();

        Tab abaCursos = new Tab("Cursos", cursos);
        Tab abaDisciplinas = new Tab("Disciplinas", disciplinas);
        Tab abaProfessores = new Tab("Professores", professores);
        Tab abaAlunos = new Tab("Alunos", alunos);
        Tab abaTurmas = new Tab("Turmas", turmas);

        // quando troca de aba, recarrega (para os combos pegarem cadastros novos)
        abaCursos.setOnSelectionChanged(e -> { if (abaCursos.isSelected()) cursos.carregar(); });
        abaDisciplinas.setOnSelectionChanged(e -> { if (abaDisciplinas.isSelected()) disciplinas.carregar(); });
        abaProfessores.setOnSelectionChanged(e -> { if (abaProfessores.isSelected()) professores.carregar(); });
        abaAlunos.setOnSelectionChanged(e -> { if (abaAlunos.isSelected()) alunos.carregar(); });
        abaTurmas.setOnSelectionChanged(e -> { if (abaTurmas.isSelected()) turmas.carregar(); });

        TabPane abas = new TabPane(abaCursos, abaDisciplinas, abaProfessores, abaAlunos, abaTurmas);
        abas.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        setCenter(abas);

        cursos.carregar();
    }
}
