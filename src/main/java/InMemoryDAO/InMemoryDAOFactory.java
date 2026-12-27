package InMemoryDAO;

import DAO.*;

public class InMemoryDAOFactory implements DAOFactory {

    private final StageDAO stageDAO = new InMemoryStageDAO();
    private final IscrizioneDAO iscrizioneDAO = new InMemoryIscrizioneDAO();
    private final BallerinoDAO ballerinoDAO = new InMemoryBallerinoDAO();
    private final OrganizzatoreDAO organizzatoreDAO = new InMemoryOrganizzatoreDAO();

    @Override
    public StageDAO getStageDAO() {
        return stageDAO;
    }

    @Override
    public IscrizioneDAO getIscrizioneDAO() {
        return iscrizioneDAO;
    }

    @Override
    public BallerinoDAO getBallerinoDAO() {
        return ballerinoDAO;
    }

    @Override
    public OrganizzatoreDAO getOrganizzatoreDAO() {
        return organizzatoreDAO;
    }
}