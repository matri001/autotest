package cloud.poms;

import cloud.components.CloudComponentFactory;

public class PageManager {
    public enum Page { LOGIN, DASHBOARD, MANAGECLIENTS  }

    public static <T> T getPage(Page page, CloudComponentFactory factory) {
        switch (page) {
            case LOGIN:
                return (T) new PageLogin(factory);
            case DASHBOARD:
                return (T) new PageDashboard(factory);
            case MANAGECLIENTS:
                return (T) new PageManageClients(factory);
            default:
                throw new IllegalArgumentException("Unknown page: " + page);
        }
    }
}
