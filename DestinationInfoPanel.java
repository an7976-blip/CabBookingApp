package frontend;

import backend.Cab;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;
import java.util.List;

public class DestinationInfoPanel extends JPanel {

    private String destination;
    private JPanel contentPanel;
    private JScrollPane scrollPane;
    
    private final Color INDIGO_DARK = new Color(75, 0, 130);
    private final Color INDIGO_MEDIUM = new Color(106, 90, 205);
    private final Color INDIGO_LIGHT = new Color(138, 43, 226);

    private static final Map<String, Double> LOCATION_DISTANCES = new HashMap<>();
    private static final Map<String, String> DESTINATION_INFO = new HashMap<>();
    private static final Map<String, List<String>> NEARBY_ATTRACTIONS = new HashMap<>();
    
    static {

        LOCATION_DISTANCES.put("SRM University", 0.0);
        LOCATION_DISTANCES.put("Your Location", 0.0);
        LOCATION_DISTANCES.put("Gudvancheri", 5.0);
        LOCATION_DISTANCES.put("Vandalur", 15.0);
        LOCATION_DISTANCES.put("Tambram", 25.0);
        LOCATION_DISTANCES.put("Chennai Central", 60.0);
        LOCATION_DISTANCES.put("Pondicherry", 150.0);
        LOCATION_DISTANCES.put("Tambram Sanatorium", 28.0);
        LOCATION_DISTANCES.put("Chromepet", 35.0);
        LOCATION_DISTANCES.put("Saidapet", 45.0);
        LOCATION_DISTANCES.put("Pallavaram", 48.0);
        LOCATION_DISTANCES.put("Tirusulam", 50.0);
        LOCATION_DISTANCES.put("Meenambakkam", 52.0);
        LOCATION_DISTANCES.put("St. Thomas Mount", 55.0);
        LOCATION_DISTANCES.put("Guindy", 58.0);
        LOCATION_DISTANCES.put("Mambalam", 62.0);
        LOCATION_DISTANCES.put("Kodambakkam", 65.0);
        LOCATION_DISTANCES.put("Velachery", 55.0);
        LOCATION_DISTANCES.put("Chennai Egmore", 65.0);
        LOCATION_DISTANCES.put("Chennai Park", 68.0);
        LOCATION_DISTANCES.put("Perambur", 70.0);
        LOCATION_DISTANCES.put("Thiruvallur", 90.0);
        LOCATION_DISTANCES.put("Arakkonam", 110.0);
        LOCATION_DISTANCES.put("Gummidipundi", 120.0);
        LOCATION_DISTANCES.put("Chennai Beach", 65.0);
        LOCATION_DISTANCES.put("Besant Nagar", 75.0);
        LOCATION_DISTANCES.put("Kovalam", 80.0);
        
        DESTINATION_INFO.put("SRM University", "SRM University in Chennai stands as one of India's premier educational institutions, renowned for its excellence in engineering, medicine, management, and scientific research. The sprawling campus features state-of-the-art laboratories, modern classrooms, extensive libraries, and world-class sports facilities. With collaborations with international universities and a diverse student body from over 50 countries, SRM offers a truly global learning environment. The university is particularly known for its strong industry connections, excellent placement records, and cutting-edge research in fields like artificial intelligence, biotechnology, and nanotechnology. Students benefit from numerous clubs, cultural activities, and entrepreneurship programs that foster holistic development.");
        
        DESTINATION_INFO.put("Gudvancheri", "Gudvancheri is rapidly emerging as one of Chennai's most sought-after suburban residential areas, offering the perfect blend of peaceful living and urban connectivity. This charming locality has undergone remarkable transformation in recent years, with modern apartment complexes, gated communities, and excellent infrastructure development. The area boasts well-maintained roads, reliable public transport including frequent buses and suburban trains, and proximity to major IT corridors. Residents enjoy access to quality schools, healthcare facilities, shopping centers, and recreational spaces. The peaceful environment, away from the city's hustle, combined with affordable real estate prices, makes Gudvancheri an ideal choice for families and working professionals seeking a balanced lifestyle.");
        
        DESTINATION_INFO.put("Vandalur", "Vandalur is synonymous with wildlife conservation and natural beauty, home to the magnificent Arignar Anna Zoological Park, which spans over 1,300 acres and houses more than 2,500 species of flora and fauna. As one of the largest zoos in South Asia, it attracts nature enthusiasts, families, and researchers from around the world. Beyond the zoo, Vandalur serves as a crucial transportation hub with its proximity to Chennai International Airport, making it convenient for air travelers. The area has seen significant residential and commercial development, with modern amenities, shopping centers, and educational institutions. The blend of natural attractions and urban facilities creates a unique living environment that appeals to diverse demographics.");
        
        DESTINATION_INFO.put("Tambram", "Tambaram stands as one of Chennai's most vibrant and strategically important suburbs, functioning as a major commercial, educational, and transportation hub. The area's identity is defined by its iconic railway station, one of the busiest in South India, connecting millions of commuters daily. Tambaram hosts numerous educational institutions ranging from schools to engineering colleges, creating a youthful, energetic atmosphere. The bustling markets offer everything from traditional Tamil Nadu handicrafts to modern electronics and fashion. Food lovers relish the authentic South Indian cuisine available at countless eateries, while the mix of old Tamil culture and modern urban lifestyle creates a fascinating socio-cultural landscape. The area's excellent connectivity makes it a preferred residential and commercial destination.");
        
        DESTINATION_INFO.put("Chennai Central", "Chennai Central Railway Station represents the historical and architectural grandeur of colonial India, with its stunning Gothic Revival architecture featuring pointed arches, ornate details, and imposing facades. Built in 1873, this UNESCO heritage building serves as the primary railway terminus for Chennai, handling millions of passengers annually. The station area buzzes with activity, surrounded by historic markets, government buildings, and cultural landmarks. The nearby neighborhoods showcase Chennai's rich heritage through temples, museums, and traditional bazaars. Modern shopping centers and dining establishments coexist with century-old businesses, creating a captivating blend of old and new. The area's historical significance, combined with its role as a transportation nerve center, makes it essential to understanding Chennai's evolution.");
        
        DESTINATION_INFO.put("Pondicherry", "Pondicherry, officially Puducherry, offers a mesmerizing blend of French colonial elegance and traditional Indian spirituality, creating an atmosphere unlike anywhere else in India. The White Town area features charming cobblestone streets lined with colorful colonial buildings, boutique cafes, art galleries, and bakeries that transport visitors to a European village. The iconic Promenade Beach provides stunning sunrise views and leisurely walks along the Bay of Bengal. Auroville, the international experimental township dedicated to human unity, attracts spiritual seekers and eco-conscious travelers. The Sri Aurobindo Ashram offers peace and meditation opportunities. Pondicherry's unique cuisine fuses French techniques with South Indian flavors, creating memorable culinary experiences. The laid-back atmosphere, artistic vibe, and spiritual energy make it a perfect weekend getaway destination.");
        
        DESTINATION_INFO.put("Tambram Sanatorium", "Tambaram Sanatorium holds a distinguished place in Chennai's healthcare landscape, serving as a premier medical facility specializing in respiratory diseases and tuberculosis treatment for over a century. The institution combines historical significance with modern medical advancements, providing comprehensive healthcare services with compassion and expertise. The surrounding residential areas offer a peaceful, healing environment with tree-lined streets, parks, and community spaces. The locality has developed excellent infrastructure including quality schools, shopping centers, and recreational facilities, making it suitable for families. The medical facility's reputation attracts healthcare professionals and patients from across India, contributing to the area's diverse, educated community.");
        
        DESTINATION_INFO.put("Chromepet", "Chromepet thrives as a bustling commercial and residential hub, celebrated for its vibrant markets, traditional leather goods industry, and lively community spirit. The area's wholesale markets attract traders and shoppers from across Tamil Nadu, offering competitive prices on everything from leather products to textiles and electronics. Chromepet's strategic location provides excellent connectivity via road and rail, making it convenient for commuters working in various parts of Chennai. The neighborhood features a mix of traditional homes and modern apartment complexes, schools, colleges, and healthcare facilities. Local eateries serve authentic South Indian delicacies, while shopping streets offer traditional Tamil Nadu crafts and modern fashion. The energetic atmosphere and community-oriented culture make Chromepet a desirable residential and commercial destination.");
        
        DESTINATION_INFO.put("Saidapet", "Saidapet represents one of Chennai's oldest and most historically significant neighborhoods, housing the Madras High Court and numerous government offices that make it the city's judicial nerve center. The area's rich history is evident in its ancient temples, traditional architecture, and long-established businesses that have served generations. The vibrant local markets offer fresh produce, flowers, and traditional goods, while the Adyar River flowing nearby adds natural beauty. Saidapet combines tradition with modernity through its mix of heritage buildings and contemporary structures, old temples and modern shopping centers. The strong community bonds, cultural festivals, and deep-rooted traditions create a unique social fabric. Excellent connectivity and growing infrastructure continue to enhance the area's appeal.");
        
        DESTINATION_INFO.put("Pallavaram", "Pallavaram occupies a strategic position near Chennai International Airport, making it crucial for aviation-related businesses, logistics, and tourism. The area has witnessed rapid development with modern residential complexes, commercial establishments, and improved infrastructure. Ancient temples scattered throughout the locality remind visitors of its historical significance, while modern amenities cater to contemporary needs. The proximity to the airport makes Pallavaram attractive for business travelers and families seeking convenient air connectivity. Educational institutions, healthcare facilities, shopping centers, and entertainment venues serve the growing population. The mix of industrial, residential, and commercial zones creates diverse employment opportunities, attracting young professionals and families.");

        DESTINATION_INFO.put("Tirusulam", "Tirusulam offers a serene escape from urban chaos, characterized by ancient temples, peaceful residential areas, and spiritual ambiance. This historic suburb is dotted with century-old temples featuring traditional Dravidian architecture, intricate carvings, and religious festivals that maintain cultural heritage. The area's relatively underdeveloped nature provides green spaces, fresh air, and a slower pace of life appealing to those seeking tranquility. Despite its peaceful character, Tirusulam maintains good connectivity to Chennai's major areas, making it suitable for those who work in the city but prefer quieter home environments. The growing residential development brings modern amenities while preserving the area's traditional charm and spiritual character.");
        
        DESTINATION_INFO.put("Meenambakkam", "Meenambakkam serves as a vital gateway to Chennai, strategically located adjacent to the international airport and featuring excellent transportation infrastructure. The area has evolved from a quiet suburb into a bustling zone with modern residential complexes, business hotels, and commercial establishments catering to travelers and airport workers. The Meenambakkam Railway Station provides convenient rail connectivity, while road networks link to all parts of Chennai. Aviation-related businesses, cargo facilities, and logistics companies contribute to robust employment opportunities. The area offers various dining options, shopping centers, and entertainment venues. The cosmopolitan atmosphere created by international travelers and diverse workforce makes Meenambakkam a dynamic, globally connected locality.");
        
        DESTINATION_INFO.put("St. Thomas Mount", "St. Thomas Mount rises as a sacred hill of immense religious and historical significance, crowned by the magnificent St. Thomas Basilica built in the 16th century. According to Christian tradition, this is where St. Thomas, one of Jesus Christ's apostles, was martyred in 72 CE. The hilltop church attracts thousands of pilgrims and tourists annually, offering panoramic views of Chennai's sprawling landscape. The peaceful ambiance, spiritual energy, and architectural beauty create a contemplative atmosphere perfect for reflection and prayer. The surrounding area has developed with residential colonies, educational institutions, and commercial establishments while maintaining its spiritual character. The annual feast of St. Thomas draws devotees from around the world, making it a significant pilgrimage destination.");
        
        DESTINATION_INFO.put("Guindy", "Guindy stands as Chennai's premier educational and ecological hub, housing the prestigious Indian Institute of Technology Madras (IIT Madras) and the lush Guindy National Park, one of the smallest national parks in India yet remarkably rich in biodiversity. The park provides a green lung for the city, hosting blackbucks, spotted deer, snakes, and numerous bird species. IIT Madras contributes an intellectual vibrancy with cutting-edge research, international conferences, and cultural events. The area also features the Children's Park, Snake Park, and scenic Adyar River walks. Modern residential complexes and commercial centers serve students, faculty, and working professionals. The unique combination of academic excellence, natural beauty, and urban convenience makes Guindy highly sought-after for living and studying.");
        
        DESTINATION_INFO.put("Mambalam", "Mambalam pulses with energy as one of Chennai's most vibrant residential and commercial zones, famous for its bustling markets, railway connectivity, and cultural richness. The streets are lined with traditional jewelry shops, silk saree stores, modern boutiques, and electronic showrooms catering to diverse shopping needs. Mambalam's excellent railway connectivity makes it convenient for commuters, while the mix of traditional homes and modern apartment buildings houses a diverse population. The area is known for its authentic South Indian restaurants, traditional sweet shops, and cultural institutions. The Venkatesa Perumal Temple and other historic structures maintain cultural heritage while the modern infrastructure meets contemporary needs. The neighborhood's dynamic character attracts families, professionals, and students alike.");
        
        DESTINATION_INFO.put("Kodambakkam", "Kodambakkam reigns as the beating heart of Tamil cinema, often called 'Kollywood,' housing numerous film studios, production houses, theaters, and entertainment establishments. The area buzzes with creative energy as filmmakers, actors, technicians, and aspiring artists pursue their cinematic dreams. Beyond the glamorous film industry, Kodambakkam features residential neighborhoods, schools, shopping centers, and healthcare facilities. The cosmopolitan atmosphere created by the entertainment industry attracts people from diverse backgrounds. Traditional temples and modern multiplexes coexist, while authentic South Indian eateries serve alongside trendy cafes. The cultural vibrancy, creative opportunities, and urban amenities make Kodambakkam exciting for residents and visitors interested in Tamil cinema and culture.");
        
        DESTINATION_INFO.put("Velachery", "Velachery has transformed dramatically into Chennai's thriving IT and residential hub, symbolizing the city's technological advancement and urban development. The area hosts numerous IT parks, business process outsourcing centers, and technology companies employing thousands of professionals. Modern apartment complexes, gated communities, and luxury villas cater to the growing population of IT professionals and their families. The Phoenix Marketcity mall offers world-class shopping, dining, and entertainment options. Velachery Lake provides natural beauty and recreational opportunities despite rapid urbanization. Quality schools, hospitals, restaurants, and entertainment venues serve the cosmopolitan community. The excellent infrastructure, employment opportunities, and modern lifestyle amenities make Velachery one of Chennai's most desirable residential and business destinations.");
        
        DESTINATION_INFO.put("Chennai Egmore", "Chennai Egmore Railway Station stands as an architectural masterpiece of Victorian elegance, featuring red-brick construction, ornate details, and historical significance dating back to 1908. The station serves as a major terminus connecting Chennai to southern Tamil Nadu and Kerala, handling millions of passengers annually. The surrounding area is rich in cultural attractions including the Government Museum with its outstanding bronze gallery, National Art Gallery, and Connemara Public Library. The neighborhood combines colonial heritage buildings with modern commercial establishments. Traditional markets, street food vendors, and contemporary shopping centers create a diverse commercial landscape. The area's historical importance, cultural richness, and transportation connectivity make it essential to Chennai's identity and urban fabric.");
        
        DESTINATION_INFO.put("Chennai Park", "Chennai Park area near Egmore offers peaceful green retreats amidst urban density, featuring well-maintained parks, recreational facilities, and community spaces perfect for relaxation and outdoor activities. Families frequent these parks for morning walks, evening exercise, and children's play, while fitness enthusiasts utilize jogging tracks and outdoor gym equipment. The lush greenery provides respite from concrete jungles, with shaded pathways, benches, and landscaped gardens creating serene environments. The area also features sports facilities for cricket, tennis, and other activities. Cultural events and community gatherings occasionally take place in these spaces, fostering social connections. The availability of such green spaces enhances quality of life for nearby residents and visitors seeking natural beauty within the urban environment.");
        
        DESTINATION_INFO.put("Perambur", "Perambur functions as an important industrial and residential area, historically known for manufacturing, particularly the Integral Coach Factory producing railway coaches. The area's industrial heritage has shaped its character, with working-class neighborhoods, markets, and community institutions serving generations of residents. Perambur features a mix of traditional Tamil architecture and modern structures, old temples and contemporary shopping centers. The railway station provides excellent connectivity, while road networks link to other parts of Chennai. Local markets offer affordable goods, from fresh produce to household items and clothing. The strong community spirit, cultural traditions, and hardworking population create a grounded, authentic urban experience. Recent development brings improved infrastructure and modern amenities while maintaining the area's industrial roots and cultural identity.");
        
        DESTINATION_INFO.put("Thiruvallur", "Thiruvallur serves as a district headquarters steeped in history, featuring magnificent temples showcasing Dravidian architectural brilliance and natural water bodies adding scenic beauty. The ancient Veeraraghava Swamy Temple attracts devotees and architecture enthusiasts with its intricate carvings and religious significance. The district is known for its agricultural heritage, traditional crafts, and cultural festivals celebrating Tamil traditions. Natural lakes and reservoirs provide water resources and recreational opportunities. The area has been witnessing development with improved infrastructure, educational institutions, and healthcare facilities while maintaining its historical character. The blend of spiritual heritage, natural beauty, agricultural economy, and growing modernization creates a unique identity distinct from Chennai's urban landscape.");
        
        DESTINATION_INFO.put("Arakkonam", "Arakkonam functions as a crucial railway junction connecting multiple train routes across Tamil Nadu and beyond, making it strategically important for transportation and logistics. The town features several historically significant temples including the famous Veeramakaliamman Temple, attracting devotees throughout the year. The area serves as a commercial center for surrounding agricultural regions, with markets trading in grains, livestock, and agricultural products. Educational institutions and healthcare facilities serve the local population and surrounding villages. The railway junction creates employment opportunities and commercial activity, while traditional industries and agriculture sustain the local economy. Arakkonam maintains small-town charm with friendly communities, traditional festivals, and authentic Tamil culture, offering a glimpse into non-metropolitan Tamil Nadu lifestyle.");
        
        DESTINATION_INFO.put("Gummidipundi", "Gummidipundi enchants visitors as a coastal paradise featuring pristine beaches, the ecologically important Pulicat Lake, and abundant natural beauty perfect for nature lovers and birdwatchers. Pulicat Lake, India's second-largest brackish water lagoon, hosts thousands of migratory birds including flamingos, pelicans, and painted storks during winter months. The area's beaches offer serene shores ideal for peaceful walks, swimming, and enjoying spectacular sunsets away from crowded tourist spots. The fishing villages provide insights into traditional coastal livelihoods, with fresh seafood available at local eateries. The laid-back atmosphere, natural beauty, and authentic coastal culture make Gummidipundi perfect for weekend getaways and eco-tourism. Conservation efforts aim to preserve the delicate ecosystem while promoting sustainable tourism.");
        
        DESTINATION_INFO.put("Chennai Beach", "Chennai Beach, popularly known as Marina Beach, stretches as India's longest urban beach, extending over 13 kilometers along the Bay of Bengal coast. This iconic landmark defines Chennai's identity, attracting locals and tourists for morning walks, evening strolls, and weekend recreation. The beach promenade features statues of Tamil leaders and freedom fighters, highlighting cultural and political history. Hawkers sell local snacks like sundal, murukku, and bajji, while street performers entertain crowds. The golden sands witness romantic sunsets, children building sandcastles, and fitness enthusiasts exercising. Cultural events, festivals, and political gatherings occasionally take place here, making it a vibrant public space. Despite urbanization challenges, Marina Beach remains Chennai's most beloved natural asset and social gathering place.");
        
        DESTINATION_INFO.put("Besant Nagar", "Besant Nagar, affectionately called Bessie, represents Chennai's upscale, cosmopolitan lifestyle with its beautiful Elliot's Beach, international dining scene, and cultural sophistication. The beach road is lined with trendy cafes, restaurants serving global cuisines, boutique stores, and ice cream parlors attracting young professionals and families. The Theosophical Society campus offers peaceful gardens, historic library, and spiritual atmosphere amidst urban surroundings. Residential areas feature well-maintained streets, modern apartments, and villas housing affluent families. The cosmopolitan demographic creates an international flavor with diverse cultural events and cuisine options. Quality schools, healthcare facilities, and shopping centers serve residents' needs. Besant Nagar's blend of beach lifestyle, cultural sophistication, and modern amenities makes it one of Chennai's most desirable neighborhoods.");
        
        DESTINATION_INFO.put("Kovalam", "Kovalam charms visitors as a picturesque fishing village offering tranquil beaches, traditional temples, and authentic coastal lifestyle away from tourist crowds and commercial development. The pristine shores provide perfect settings for quiet contemplation, meditation, and connecting with nature's rhythms. Traditional fishing communities maintain age-old practices, with colorful boats dotting the shoreline and fishermen casting nets. The temples feature traditional architecture and host local festivals preserving cultural heritage. The simple, authentic lifestyle offers respite from modern urban stress, attracting those seeking peace and natural beauty. Fresh seafood prepared in traditional Tamil style delights food lovers. The unspoiled character, serene atmosphere, and genuine cultural experiences make Kovalam ideal for travelers seeking offbeat destinations and meaningful connections with coastal communities.");

        // EXPANDED attractions with malls, airports, and cafes
        NEARBY_ATTRACTIONS.put("SRM University", List.of(
            "Marina Beach", "Kapaleeshwarar Temple", "Chennai Central Station",
            "Phoenix Marketcity Mall", "Express Avenue Mall", "Cafe Coffee Day Campus",
            "Mahabalipuram Shore Temple", "DakshinaChitra Museum"
        ));
        
        NEARBY_ATTRACTIONS.put("Gudvancheri", List.of(
            "Guduvancheri Lake", "SRM University", "Tambaram Railway Station",
            "Grand Square Mall", "Local Markets", "Cafe Coffee Day Tambaram",
            "Vandalur Zoo", "Muttukadu Boat House"
        ));
        
        NEARBY_ATTRACTIONS.put("Vandalur", List.of(
            "Arignar Anna Zoological Park", "Crocodile Bank", "Chennai Airport",
            "Grand Square Mall", "Madras Crocodile Bank", "Starbucks IT Corridor",
            "Muttukadu Backwaters", "Kovalam Beach"
        ));
        
        NEARBY_ATTRACTIONS.put("Tambram", List.of(
            "Velachery Lake", "Phoenix Marketcity Mall", "Adyar River",
            "Ampa Skywalk Mall", "Tambaram Railway Station", "Cafe Coffee Day Velachery",
            "Guindy National Park", "Chennai Trade Centre"
        ));
        
        NEARBY_ATTRACTIONS.put("Chennai Central", List.of(
            "Chennai Fort", "Marina Beach", "Government Museum",
            "Express Avenue Mall", "Chennai Central Station", "The Coffee Bean & Tea Leaf",
            "Parthasarathy Temple", "Ripon Building"
        ));
        
        NEARBY_ATTRACTIONS.put("Pondicherry", List.of(
            "Promenade Beach", "Sri Aurobindo Ashram", "Auroville",
            "Le Dupleix Hotel Cafe", "Baker Street Cafe", "Cafe des Arts",
            "Paradise Beach", "Serenity Beach", "Bharathi Park"
        ));
        
        NEARBY_ATTRACTIONS.put("Tambram Sanatorium", List.of(
            "Tambaram Railway Station", "Velachery Lake", "Guindy National Park",
            "Phoenix Marketcity Mall", "Ampa Skywalk Mall", "Cafe Coffee Day",
            "Chromepet Market", "Chennai Trade Centre"
        ));
        
        NEARBY_ATTRACTIONS.put("Chromepet", List.of(
            "Chromepet Railway Station", "Saidapet Court", "T. Nagar Shopping District",
            "Grand Square Mall", "Local Leather Markets", "Barista Cafe",
            "Guindy Park", "St. Thomas Mount"
        ));
        
        NEARBY_ATTRACTIONS.put("Saidapet", List.of(
            "Guindy National Park", "Saidapet Railway Station", "IIT Madras",
            "Phoenix Marketcity Mall", "Adyar River Walk", "Cafe Coffee Day Saidapet",
            "Raj Bhavan", "Anna Centenary Library"
        ));
        
        NEARBY_ATTRACTIONS.put("Pallavaram", List.of(
            "Chennai International Airport", "Pallavaram Railway Station", "Meenambakkam",
            "Grand Mall", "Pallavaram Cantonment", "Airport Cafe",
            "Chromepet Market", "Pammal Churches"
        ));
        
        NEARBY_ATTRACTIONS.put("Tirusulam", List.of(
            "Thiruporur Temple", "Guduvancheri Lake", "SRM University",
            "Chennai Airport", "Local Markets", "Temple Cafeterias",
            "Vandalur Zoo", "Muttukadu"
        ));
        
        NEARBY_ATTRACTIONS.put("Meenambakkam", List.of(
            "Chennai International Airport", "Meenambakkam Railway Station", "Pallavaram",
            "Airport Duty Free Shopping", "Airport Lounges", "Costa Coffee Airport",
            "GST Road Shopping", "Grand Square Mall"
        ));
        
        NEARBY_ATTRACTIONS.put("St. Thomas Mount", List.of(
            "St. Thomas Basilica", "Mount Road", "Guindy National Park",
            "Phoenix Marketcity Mall", "Little Mount Church", "Cafe Coffee Day Guindy",
            "IIT Madras Campus", "Raj Bhavan"
        ));
        
        NEARBY_ATTRACTIONS.put("Guindy", List.of(
            "IIT Madras", "Guindy National Park", "Adyar River",
            "Phoenix Marketcity Mall", "Children's Park", "The Coffee Bean Guindy",
            "Snake Park", "Anna Centenary Library"
        ));
        
        NEARBY_ATTRACTIONS.put("Mambalam", List.of(
            "T. Nagar Shopping District", "Mambalam Railway Station", "Saidapet",
            "Express Avenue Mall", "Ranganathan Street", "Cafe Coffee Day T. Nagar",
            "Ashok Pillar", "Venkatesa Perumal Temple"
        ));
        
        NEARBY_ATTRACTIONS.put("Kodambakkam", List.of(
            "Kodambakkam Railway Station", "Film Studios", "T. Nagar",
            "Express Avenue Mall", "Nungambakkam High Road", "Barista Kodambakkam",
            "Valluvar Kottam", "Thousand Lights Mosque"
        ));
        
        NEARBY_ATTRACTIONS.put("Velachery", List.of(
            "Phoenix Marketcity Mall", "Velachery Lake", "Tambaram",
            "Ampa Skywalk Mall", "IT Parks", "Starbucks Phoenix",
            "Taramani Tech Parks", "Adyar Eco Park"
        ));
        
        NEARBY_ATTRACTIONS.put("Chennai Egmore", List.of(
            "Egmore Museum", "Government Museum", "Chennai Park",
            "Express Avenue Mall", "Egmore Railway Station", "Cafe Coffee Day Egmore",
            "National Art Gallery", "Connemara Library"
        ));
        
        NEARBY_ATTRACTIONS.put("Chennai Park", List.of(
            "Egmore Railway Station", "Government Museum", "Marina Beach",
            "Express Avenue Mall", "Spencer Plaza", "The Coffee Bean",
            "Ripon Building", "Chennai Central"
        ));
        
        NEARBY_ATTRACTIONS.put("Perambur", List.of(
            "Perambur Railway Station", "V.O.C. Park", "Central Chennai",
            "Richie Street Electronics", "Burma Bazaar", "Local Cafes",
            "Integral Coach Factory", "Perambur Loco Works"
        ));
        
        NEARBY_ATTRACTIONS.put("Thiruvallur", List.of(
            "Veeraraghava Temple", "Jain Temple", "Pulicat Lake",
            "Thiruvallur Market", "Red Hills Lake", "Temple Cafeterias",
            "Poondi Reservoir", "Agricultural Fields"
        ));
        
        NEARBY_ATTRACTIONS.put("Arakkonam", List.of(
            "Arakkonam Railway Junction", "Veeramakaliamman Temple", "Ponneri",
            "Local Markets", "Railway Retiring Rooms", "Temple Food Stalls",
            "Agricultural Markets", "Nearby Villages"
        ));
        
        NEARBY_ATTRACTIONS.put("Gummidipundi", List.of(
            "Pulicat Lake", "Beach Resorts", "Vedanthangal Bird Sanctuary",
            "Seafood Restaurants", "Flamingo Festival Grounds", "Beach Cafes",
            "Fishing Villages", "Backwater Tours"
        ));
        
        NEARBY_ATTRACTIONS.put("Chennai Beach", List.of(
            "Marina Beach", "Anna Statue", "Ice House",
            "Beach Food Stalls", "Chennai Central", "Beach Cafes",
            "Vivekananda House", "Santhome Cathedral"
        ));
        
        NEARBY_ATTRACTIONS.put("Besant Nagar", List.of(
            "Elliot's Beach", "Theosophical Society", "Ashtalakshmi Temple",
            "Amethyst Cafe", "Besant Nagar Beach Cafes", "Chamiers Cafe",
            "Broken Bridge", "Adyar Banyan Tree"
        ));
        
        NEARBY_ATTRACTIONS.put("Kovalam", List.of(
            "Kovalam Beach", "Kovalam Temple", "Pulicat Lake",
            "Beach Resorts", "Local Seafood Shacks", "Traditional Eateries",
            "Fishing Villages", "Backwater Views"
        ));
    }

    public DestinationInfoPanel() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(400, 600));
        setOpaque(false); // Make transparent for animated background

        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false); // Transparent
        contentPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        add(scrollPane, BorderLayout.CENTER);

        showDefaultMessage();
    }

    // Same animated background as JourneyPanel/LoginPanel/LaunchPanel
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Premium gradient background
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(76, 41, 130),
            0, h, new Color(138, 43, 226)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, w, h);

        // Subtle animated circles
        g2d.setColor(new Color(255, 255, 255, 10));
        int time = (int) (System.currentTimeMillis() / 50);
        for (int i = 0; i < 5; i++) {
            int offset = (time + i * 100) % (h + 200);
            g2d.fillOval(w / 2 - 100 + i * 40, offset - 100, 150, 150);
        }

        g2d.dispose();
    }

    private void showDefaultMessage() {
        contentPanel.removeAll();
        JLabel defaultLabel = new JLabel("<html><center>📍 Select a destination<br>to explore attractions</center></html>");
        defaultLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        defaultLabel.setForeground(Color.WHITE);
        defaultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(Box.createVerticalGlue());
        contentPanel.add(defaultLabel);
        contentPanel.add(Box.createVerticalGlue());
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    public void showDestinationInfo(String dest) {
        this.destination = dest;
        contentPanel.removeAll();

        // Title
        JLabel titleLabel = new JLabel(dest);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(10));

        // Google Maps button with premium gradient (already perfect from your code)
        JButton mapsButton = new JButton("📍 View on Google Maps") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(138, 43, 226),
                    0, getHeight(), new Color(106, 90, 205)
                );
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                g2.setColor(new Color(255, 255, 255, 50));
                g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() / 2, 25, 25);
                
                g2.setColor(new Color(0, 0, 0, 80));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 25, 25);
                
                g2.dispose();
                super.paintComponent(g);
            }
        };

        mapsButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        mapsButton.setForeground(Color.WHITE);
        mapsButton.setFocusPainted(false);
        mapsButton.setBorderPainted(false);
        mapsButton.setContentAreaFilled(false);
        mapsButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mapsButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        mapsButton.setMaximumSize(new Dimension(300, 50));
        mapsButton.setPreferredSize(new Dimension(300, 50));
        mapsButton.setBorder(new EmptyBorder(12, 25, 12, 25));

        mapsButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                mapsButton.setFont(new Font("Segoe UI", Font.BOLD, 17));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                mapsButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
            }
        });

        mapsButton.addActionListener(e -> openGoogleMaps(dest));
        contentPanel.add(mapsButton);
        contentPanel.add(Box.createVerticalStrut(15));

        // About section with rounded edges
        JLabel aboutLabel = new JLabel("About This Place:");
        aboutLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        aboutLabel.setForeground(Color.WHITE);
        aboutLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(aboutLabel);
        contentPanel.add(Box.createVerticalStrut(10));

        String info = DESTINATION_INFO.getOrDefault(dest, "Unique destination worth exploring!");
        
        // Info area with rounded background
        JTextArea infoArea = new JTextArea(info) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(INDIGO_MEDIUM);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        infoArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoArea.setForeground(Color.WHITE);
        infoArea.setOpaque(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setEditable(false);
        infoArea.setBorder(new EmptyBorder(12, 12, 12, 12));
        infoArea.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(infoArea);
        contentPanel.add(Box.createVerticalStrut(20));

        // Attractions section
        JLabel attractionsLabel = new JLabel("Nearby Attractions & Places:");
        attractionsLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        attractionsLabel.setForeground(Color.WHITE);
        attractionsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(attractionsLabel);
        contentPanel.add(Box.createVerticalStrut(12));

        List<String> attractions = NEARBY_ATTRACTIONS.getOrDefault(dest, new ArrayList<>());
        if (attractions.isEmpty()) {
            JLabel noAttr = new JLabel("Discover its unique charm!");
            noAttr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            noAttr.setForeground(Color.WHITE);
            noAttr.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(noAttr);
        } else {
            // 2-column grid layout for attractions
            JPanel attractionsGrid = new JPanel(new GridLayout(0, 2, 10, 10));
            attractionsGrid.setOpaque(false);
            attractionsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
            attractionsGrid.setMaximumSize(new Dimension(370, Integer.MAX_VALUE));
            
            for (String attr : attractions) {
                JPanel attrBox = createAttractionBox(attr);
                attractionsGrid.add(attrBox);
            }
            
            contentPanel.add(attractionsGrid);
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JPanel createAttractionBox(String attraction) {
        // Rounded attraction boxes
        JPanel box = new JPanel(new BorderLayout(6, 6)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(INDIGO_MEDIUM);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(INDIGO_LIGHT);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        box.setOpaque(false);
        box.setBorder(new EmptyBorder(8, 8, 8, 8));

        JLabel nameLabel = new JLabel("<html>" + attraction + "</html>");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        nameLabel.setForeground(Color.WHITE);

        JButton mapButton = new JButton("📍");
        mapButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        mapButton.setBackground(INDIGO_LIGHT);
        mapButton.setForeground(Color.WHITE);
        mapButton.setFocusPainted(false);
        mapButton.setBorderPainted(false);
        mapButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mapButton.setPreferredSize(new Dimension(30, 25));
        mapButton.addActionListener(e -> openGoogleMaps(attraction));

        box.add(nameLabel, BorderLayout.CENTER);
        box.add(mapButton, BorderLayout.EAST);

        return box;
    }

    private void openGoogleMaps(String location) {
        try {
            String url = "https://www.google.com/maps/search/?api=1&query=" + location.replace(" ", "+");
            Desktop.getDesktop().browse(new URI(url));
        } catch (IOException | URISyntaxException ex) {
            ex.printStackTrace();
        }
    }

    public double estimateFare(Cab c, String source, String destination) {
        double srcDist = LOCATION_DISTANCES.getOrDefault(source, 50.0);
        double dstDist = LOCATION_DISTANCES.getOrDefault(destination, 50.0);
        double travelDistance = Math.abs(dstDist - srcDist);
        if (travelDistance < 1.0) travelDistance = 1.0;
        double basePrice = (travelDistance * 15.0) + 50.0;
        
        double multiplier = switch (c.getCategory()) {
            case "Luxury" -> 2.0;
            case "Premium" -> 1.5;
            default -> 1.0;
        };
        return basePrice * multiplier;
    }

    public int estimateETA(String source, String destination) {
        double srcDist = LOCATION_DISTANCES.getOrDefault(source, 50.0);
        double dstDist = LOCATION_DISTANCES.getOrDefault(destination, 50.0);
        double travelDistance = Math.abs(dstDist - srcDist);
        if (travelDistance < 1.0) travelDistance = 1.0;
        Random rnd = new Random();
        int baseTime = (int) (travelDistance * 1.5);
        int eta = baseTime + rnd.nextInt(5);
        if (eta < 5) return 5;
        return eta;
    }
}
