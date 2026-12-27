package DAO;

public interface DAOFactory {
    StageDAO getStageDAO();
    IscrizioneDAO getIscrizioneDAO();
    BallerinoDAO getBallerinoDAO();
    OrganizzatoreDAO getOrganizzatoreDAO();
}
