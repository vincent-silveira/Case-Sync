package utility.others;

import ui.common.forms.ComplaintForm;
import ui.common.forms.EvidenceForm;
import ui.common.forms.OfficerForm;
import ui.common.forms.StatementForm;
import ui.common.forms.StationForm;
import ui.common.forms.SuspectForm;
import ui.views.ViewPanel;
import ui.views.SettingPanel;
import ui.root.UserInterfacePanel;
import data.session.GlobalSession;

public class FormOpener {

    public static void openOfficerForm(String type) {
        new OfficerForm(type).setVisible(false);
    }

    public static void openStationForm(String type) {
        new StationForm(type).setVisible(false);
    }

    public static void openComplaintsPanel() {
        GlobalSession.currentPanelName = "Complaint";
        GlobalSession.currentPanel = new ViewPanel();

        UserInterfacePanel.loadNavigationPanel();
    }

    public static void openSuspectsPanel() {
        GlobalSession.currentPanelName = "Suspect";
        GlobalSession.currentPanel = new ViewPanel();

        UserInterfacePanel.loadNavigationPanel();
    }

    public static void openComplaintForm(String type) {
        new ComplaintForm(type).setVisible(false);
    }

    public static void openSuspectForm(String type) {
        new SuspectForm(type).setVisible(false);
    }

    public static void openStatementForm(String type) {
        new StatementForm(type).setVisible(false);
    }

    public static void openEvidenceForm(String type) {
        new EvidenceForm(type).setVisible(false);
    }

    public static void openSettingsPanel() {
        GlobalSession.currentPanelName = "Settings";
        GlobalSession.currentPanel = new SettingPanel();

        UserInterfacePanel.loadNavigationPanel();

    }
}
