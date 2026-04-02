package com.sonymobile.somcmediarouter.provider.dlna;

import androidx.mediarouter.media.MediaRouteProvider;
import androidx.mediarouter.media.MediaRouteProviderService;
/* loaded from: classes.dex */
public class DlnaMediaRouteProviderService extends MediaRouteProviderService {
    private DlnaMediaRouteProvider mDlnaProvider;

    @Override // androidx.mediarouter.media.MediaRouteProviderService
    public MediaRouteProvider onCreateMediaRouteProvider() {
        DlnaMediaRouteProvider dlnaMediaRouteProvider = new DlnaMediaRouteProvider(this);
        this.mDlnaProvider = dlnaMediaRouteProvider;
        return dlnaMediaRouteProvider;
    }

    @Override // androidx.mediarouter.media.MediaRouteProviderService, android.app.Service
    public void onDestroy() {
        DlnaMediaRouteProvider dlnaMediaRouteProvider = this.mDlnaProvider;
        if (dlnaMediaRouteProvider != null) {
            dlnaMediaRouteProvider.terminateProvider();
        }
        super.onDestroy();
    }
}
