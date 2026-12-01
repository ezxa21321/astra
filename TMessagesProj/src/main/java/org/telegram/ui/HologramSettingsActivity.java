package org.telegram.ui;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.utils.settings.SharedSettings;

import java.util.ArrayList;

/**
 * Astra settings, organized as a compact category menu inspired by ExteraGram.
 * The MD3 master switch enables every Material 3 component currently implemented
 * by Astra; individual switches remain available for fine-grained control.
 */
public class HologramSettingsActivity extends UniversalFragment {
    private final int page;

    public HologramSettingsActivity(int page) {
        this.page = page;
    }

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);
        View result = super.createView(context);
        listView.setSections();
        listView.setSectionsDrawBackground(true);
        return result;
    }

    @Override
    protected RecyclerListView getListViewForSimpleGlass() {
        return listView;
    }

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(page == 1 ? R.string.General : page == 2 ? R.string.HologramAppearance : R.string.HologramSettings);
    }

    private String idModeName(int mode) {
        return mode == 1 ? "Telegram API" : mode == 2 ? "Bot API" : getString(R.string.HologramHide);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        if (page == 0) {
            items.add(UItem.asHeader(getString(R.string.HologramGeneralSection)));
            items.add(UItem.asButton(1, getString(R.string.General)));
            items.add(UItem.asShadow(null));
            items.add(UItem.asHeader(getString(R.string.HologramAppearance)));
            items.add(UItem.asButton(4, getString(R.string.HologramMaterial3), getString(R.string.HologramMd3Available)));
            items.add(UItem.asShadow(getString(R.string.HologramExteraCredit)));
            return;
        }
        if (page == 2) {
            items.add(UItem.asHeader(getString(R.string.HologramMaterial3)));
            items.add(UItem.asCheck(16, getString(R.string.HologramMd3EnableAll)).setChecked(SharedSettings.isHologramMd3Enabled()));
            items.add(UItem.asShadow(getString(R.string.HologramMd3EnableAllInfo)));
            items.add(UItem.asCheck(10, getString(R.string.HologramMd3Loading)).setChecked(SharedSettings.hologramMd3Loading.get()));
            items.add(UItem.asCheck(11, getString(R.string.HologramMd3Slider)).setChecked(SharedSettings.hologramMd3Slider.get()));
            items.add(UItem.asCheck(12, getString(R.string.HologramMd3Switch)).setChecked(SharedSettings.hologramMd3Switch.get()));
            items.add(UItem.asCheck(13, getString(R.string.HologramMd3ChatHeader)).setChecked(SharedSettings.hologramMd3ChatHeader.get()));
            items.add(UItem.asCheck(14, getString(R.string.HologramMd3Navigation)).setChecked(SharedSettings.hologramMd3Navigation.get()));
            items.add(UItem.asCheck(15, getString(R.string.HologramMd3Fab)).setChecked(SharedSettings.hologramMd3FloatingButton.get()));
            items.add(UItem.asCheck(5, getString(R.string.HologramMd3Player)).setChecked(SharedSettings.hologramMd3Player.get()));
            items.add(UItem.asCheck(6, getString(R.string.HologramMd3ProfileButtons)).setChecked(SharedSettings.hologramMd3ProfileButtons.get()));
            items.add(UItem.asShadow(getString(R.string.HologramMd3ScopeInfo)));
            return;
        }
        items.add(UItem.asHeader(getString(R.string.AstraLastSeenSection)));
        items.add(UItem.asCheck(7, getString(R.string.AstraRelativeLastSeen)).setChecked(SharedSettings.hologramRelativeLastSeen.get()));
        items.add(UItem.asShadow(relativeLastSeenInfo()));
        items.add(UItem.asHeader(getString(R.string.HologramProfile)));
        items.add(UItem.asCheck(2, getString(R.string.HologramHidePhone)).setChecked(SharedSettings.hologramHidePhoneNumber.get()));
        items.add(UItem.asShadow(getString(R.string.HologramHidePhoneInfo)));
        items.add(UItem.asButton(3, getString(R.string.HologramShowIdDc), idModeName(SharedSettings.hologramShowIdAndDc.get())));
        items.add(UItem.asShadow(getString(R.string.HologramIdInfo)));
    }

    /** Description plus a live preview of how a status from three hours ago looks with the current setting. */
    private String relativeLastSeenInfo() {
        long threeHoursAgo = System.currentTimeMillis() / 1000 - 3 * 60 * 60;
        String preview = LocaleController.formatDateOnline(threeHoursAgo, null);
        return getString(R.string.AstraRelativeLastSeenInfo) + "\n\n" + LocaleController.formatString(R.string.AstraPreview, preview);
    }

    private void refreshSettings() {
        listView.adapter.update(true);
        if (getParentLayout() != null) {
            getParentLayout().rebuildFragments(0);
        }
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == 1) {
            presentFragment(new HologramSettingsActivity(1));
        } else if (item.id == 4) {
            presentFragment(new HologramSettingsActivity(2));
        } else if (item.id == 16) {
            SharedSettings.setHologramMd3Enabled(!SharedSettings.isHologramMd3Enabled());
            refreshSettings();
        } else if (item.id == 5 || item.id == 6 || item.id >= 10 && item.id <= 15) {
            switch (item.id) {
                case 5: SharedSettings.hologramMd3Player.toggle(); break;
                case 6: SharedSettings.hologramMd3ProfileButtons.toggle(); break;
                case 10: SharedSettings.hologramMd3Loading.toggle(); break;
                case 11: SharedSettings.hologramMd3Slider.toggle(); break;
                case 12: SharedSettings.hologramMd3Switch.toggle(); break;
                case 13: SharedSettings.hologramMd3ChatHeader.toggle(); break;
                case 14: SharedSettings.hologramMd3Navigation.toggle(); break;
                case 15: SharedSettings.hologramMd3FloatingButton.toggle(); break;
            }
            refreshSettings();
        } else if (item.id == 7) {
            SharedSettings.hologramRelativeLastSeen.toggle();
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.updateInterfaces, 0);
            refreshSettings();
        } else if (item.id == 2) {
            SharedSettings.hologramHidePhoneNumber.toggle();
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.updateInterfaces, 0);
            refreshSettings();
        } else if (item.id == 3 && getParentActivity() != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
            builder.setTitle(getString(R.string.HologramShowIdDc));
            // Display order: Bot API, Hide, Telegram API (stored values: 2, 0, 1).
            final int[] modes = {2, 0, 1};
            builder.setItems(new CharSequence[]{idModeName(2), idModeName(0), idModeName(1)}, (dialog, index) -> {
                SharedSettings.hologramShowIdAndDc.set(modes[index]);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.updateInterfaces, 0);
                refreshSettings();
            });
            showDialog(builder.create());
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}
