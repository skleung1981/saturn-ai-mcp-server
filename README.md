# Saturn AI MCP Server

It is a Java project for learning about MCP Server using Spring AI Packages.
As a local MCP Server, the tools current support is list as below
- Weather Tool via local Weather API.

## How to build

### Build locally

1. Create a settings.xml file under user maven home directory. (e.g. ~/.m2)
    - Add your nexus credential
    ```
    <settings>
    <servers>
      <server>
        <id>nexus3-local-saturn</id>
        <username></username> <!-- Input your nexus account -->
        <password></password> <!-- Input your nexus password -->
      </server>
    </servers> 
    <mirrors>
      <mirror>
        <id>nexus3-local-saturn</id>
        <mirrorOf>*</mirrorOf>
        <name>Saturn Nexus Public Mirror</name>
        <url>https://saturn:30088/cicd/nexus/repository/maven-public/</url>
      </mirror>
    </mirrors>
    <profiles>
      <profile>
        <id>saturn-nexus-profile</id>
        <properties>
          <saturn.nexus.url>https://saturn:30088/cicd/nexus</saturn.nexus.url>
        </properties>
        <repositories>
          <repository>
            <id>nexus3-local-saturn</id>
            <url>https://saturn:30088/cicd/nexus/repository/maven-public/</url>
            <releases><enabled>true</enabled></releases>
            <snapshots><enabled>true</enabled></snapshots>
          </repository>
        </repositories>
        <pluginRepositories>
          <pluginRepository>
            <id>nexus3-local-saturn</id>
            <url>https://saturn:30088/cicd/nexus/repository/maven-public/</url>
            <releases><enabled>true</enabled></releases>
            <snapshots><enabled>true</enabled></snapshots>
          </pluginRepository>
        </pluginRepositories>
        </profile>
    </profiles>
    <activeProfiles>
      <activeProfile>saturn-nexus-profile</activeProfile>
    </activeProfiles>
    </settings>
    ```
2. Run the following command
    ```
    ./mvnw clean build install
    ```

### Build using Jenkins	
Besides rename the Jenkins template file and update the Jenkins file, some of additional setting must be done

- Create a Maven setting file in Jenkins using Jenkins Plugin (Config File Provider Plugin) in order to access the internal nexus

## Rule for pom.xml
- For artifactId, keep using the SNAPSHOT

## Rule for versioning 
- Tag format use v as prefix, such as v1.0.0 
- Update the CHANGELOG.md 