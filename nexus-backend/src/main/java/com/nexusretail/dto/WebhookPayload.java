package com.nexusretail.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class WebhookPayload {
    private String object;
    private List<Entry> entry;

    @Data
    public static class Entry {
        private String id;
        private List<Change> changes;

        @Data
        public static class Change {
            private String field;
            private Value value;

            @Data
            public static class Value {
                private String messaging_product;
                private Metadata metadata;
                private List<Message> messages;
                private List<Status> statuses;
                private List<Contact> contacts;

                @Data
                public static class Metadata {
                    @JsonProperty("display_phone_number")
                    private String displayPhoneNumber;

                    @JsonProperty("phone_number_id")
                    private String phoneNumberId;
                }

                @Data
                public static class Message {
                    private String from;
                    private String id;
                    private String timestamp;
                    private String type;
                    private Text text;
                    private Image image;
                    private Video video;
                    private Audio audio;
                    private Document document;

                    @Data
                    public static class Text {
                        private String body;
                    }

                    @Data
                    public static class Image {
                        private String id;
                        private String mime_type;
                        private String sha256;
                        private String caption;
                    }

                    @Data
                    public static class Video {
                        private String id;
                        private String mime_type;
                        private String sha256;
                        private String caption;
                    }

                    @Data
                    public static class Audio {
                        private String id;
                        private String mime_type;
                        private String sha256;
                        private String voice;
                    }

                    @Data
                    public static class Document {
                        private String id;
                        private String filename;
                        private String mime_type;
                        private String sha256;
                        private String caption;
                    }
                }

                @Data
                public static class Status {
                    private String id;
                    private String status;
                    private String timestamp;
                    private String recipient_id;
                }

                @Data
                public static class Contact {
                    private Profile profile;

                    @Data
                    public static class Profile {
                        private String name;
                    }
                }
            }
        }
    }
}

