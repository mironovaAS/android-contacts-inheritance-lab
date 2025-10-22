package ru.yandex.practicum.contacts.presentation.base;

import org.jetbrains.annotations.NotNull;

public abstract class ContactsOrderTypeUi {
    protected final String type;
    protected final boolean isSelected;

    public ContactsOrderTypeUi(@NotNull String type, boolean isSelected){
        this.type = type;
        this.isSelected = isSelected;
    }

    public String getType() {
        return type;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public abstract String createLogMessage();

}
