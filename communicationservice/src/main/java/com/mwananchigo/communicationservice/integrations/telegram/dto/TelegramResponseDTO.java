package com.mwananchigo.communicationservice.integrations.telegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TelegramResponseDTO {

    private Boolean ok;
    private Result result;

    public Boolean getOk() {
        return ok;
    }

    public void setOk(Boolean ok) {
        this.ok = ok;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {

        @JsonProperty("message_id")
        private Long messageId;

        private From from;
        private Chat chat;
        private Long date;
        private String text;

        public Long getMessageId() {
            return messageId;
        }

        public void setMessageId(Long messageId) {
            this.messageId = messageId;
        }

        public From getFrom() {
            return from;
        }

        public void setFrom(From from) {
            this.from = from;
        }

        public Chat getChat() {
            return chat;
        }

        public void setChat(Chat chat) {
            this.chat = chat;
        }

        public Long getDate() {
            return date;
        }

        public void setDate(Long date) {
            this.date = date;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class From {

        private Long id;

        @JsonProperty("is_bot")
        private Boolean isBot;

        @JsonProperty("first_name")
        private String firstName;

        private String username;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Boolean getIsBot() {
            return isBot;
        }

        public void setIsBot(Boolean isBot) {
            this.isBot = isBot;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Chat {

        private Long id;
        private String title;
        private String type;

        @JsonProperty("all_members_are_administrators")
        private Boolean allMembersAreAdministrators;

        @JsonProperty("accepted_gift_types")
        private AcceptedGiftTypes acceptedGiftTypes;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Boolean getAllMembersAreAdministrators() {
            return allMembersAreAdministrators;
        }

        public void setAllMembersAreAdministrators(Boolean allMembersAreAdministrators) {
            this.allMembersAreAdministrators = allMembersAreAdministrators;
        }

        public AcceptedGiftTypes getAcceptedGiftTypes() {
            return acceptedGiftTypes;
        }

        public void setAcceptedGiftTypes(AcceptedGiftTypes acceptedGiftTypes) {
            this.acceptedGiftTypes = acceptedGiftTypes;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AcceptedGiftTypes {

        @JsonProperty("unlimited_gifts")
        private Boolean unlimitedGifts;

        @JsonProperty("limited_gifts")
        private Boolean limitedGifts;

        @JsonProperty("unique_gifts")
        private Boolean uniqueGifts;

        @JsonProperty("premium_subscription")
        private Boolean premiumSubscription;

        @JsonProperty("gifts_from_channels")
        private Boolean giftsFromChannels;

        public Boolean getUnlimitedGifts() {
            return unlimitedGifts;
        }

        public void setUnlimitedGifts(Boolean unlimitedGifts) {
            this.unlimitedGifts = unlimitedGifts;
        }

        public Boolean getLimitedGifts() {
            return limitedGifts;
        }

        public void setLimitedGifts(Boolean limitedGifts) {
            this.limitedGifts = limitedGifts;
        }

        public Boolean getUniqueGifts() {
            return uniqueGifts;
        }

        public void setUniqueGifts(Boolean uniqueGifts) {
            this.uniqueGifts = uniqueGifts;
        }

        public Boolean getPremiumSubscription() {
            return premiumSubscription;
        }

        public void setPremiumSubscription(Boolean premiumSubscription) {
            this.premiumSubscription = premiumSubscription;
        }

        public Boolean getGiftsFromChannels() {
            return giftsFromChannels;
        }

        public void setGiftsFromChannels(Boolean giftsFromChannels) {
            this.giftsFromChannels = giftsFromChannels;
        }
    }
}