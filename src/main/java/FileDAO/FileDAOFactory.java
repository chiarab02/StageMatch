package FileDAO;

import DAO.*;

public class FileDAOFactory implements DAOFactory {

    private final BallerinoDAO ballerinoDAO = new FileBallerinoDAO();
    private final OrganizzatoreDAO organizzatoreDAO = new FileOrganizzatoreDAO();
    private final StageDAO stageDAO = new FileStageDAO(organizzatoreDAO);
    private final IscrizioneDAO iscrizioneDAO = new FileIscrizioneDAO(ballerinoDAO, stageDAO);

    @Override
    public BallerinoDAO getBallerinoDAO() {return ballerinoDAO;}

    @Override
    public OrganizzatoreDAO getOrganizzatoreDAO() {return organizzatoreDAO;}

    @Override
    public StageDAO getStageDAO() {return stageDAO;}

    @Override
    public IscrizioneDAO getIscrizioneDAO() {return iscrizioneDAO;}
}